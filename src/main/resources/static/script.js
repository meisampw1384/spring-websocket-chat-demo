document.addEventListener("DOMContentLoaded", () => {
  // ===================================
  //  ۱. گرفتن تمام عناصر DOM
  // ===================================
  const authContainer = document.getElementById("auth-container");
  const chatDashboard = document.getElementById("chat-dashboard");
  const loginForm = document.getElementById("login-form");
  const registerForm = document.getElementById("register-form");
  const showRegisterLink = document.getElementById("show-register");
  const showLoginLink = document.getElementById("show-login");
  const loginButton = document.getElementById("login-button");
  const registerButton = document.getElementById("register-button");
  const logoutButton = document.getElementById("logout-button");
  const userListElement = document.getElementById("user-list");
  const messageArea = document.getElementById("message-area");
  const messageInput = document.getElementById("message-input");
  const sendButton = document.getElementById("send-button");
  const chatHeader = document.getElementById("chat-with-user");
  const messageInputArea = document.getElementById("message-input-area");

  // ===================================
  //  ۲. متغیرهای وضعیت برنامه
  // ===================================
  let token = localStorage.getItem("jwt_token");
  let stompClient = null;
  let selectedUserId = null;

  // ===================================
  //  ۳. مدیریت احراز هویت و نمایش فرم‌ها
  // ===================================
  showRegisterLink.addEventListener("click", (e) => {
    e.preventDefault();
    loginForm.classList.add("hidden");
    registerForm.classList.remove("hidden");
  });

  showLoginLink.addEventListener("click", (e) => {
    e.preventDefault();
    registerForm.classList.add("hidden");
    loginForm.classList.remove("hidden");
  });

  registerButton.addEventListener("click", async () => {
    const username = document.getElementById("register-username").value;
    const password = document.getElementById("register-password").value;
    const displayName = document.getElementById("register-displayName").value;
    if (!username || !password || !displayName)
      return alert("لطفا تمام فیلدها را پر کنید.");

    try {
      const response = await fetch("/api/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password, displayName }),
      });
      if (!response.ok)
        throw new Error("خطا در ثبت نام. شاید نام کاربری تکراری باشد.");
      alert("ثبت نام با موفقیت انجام شد! حالا وارد شوید.");
      showLoginLink.click();
    } catch (error) {
      alert(error.message);
    }
  });

  loginButton.addEventListener("click", async () => {
    const username = document.getElementById("login-username").value;
    const password = document.getElementById("login-password").value;
    if (!username || !password)
      return alert("لطفا نام کاربری و رمز عبور را وارد کنید.");

    try {
      const response = await fetch("/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password }),
      });
      if (!response.ok) throw new Error("نام کاربری یا رمز عبور اشتباه است.");

      const data = await response.json();
      token = data.token;
      localStorage.setItem("jwt_token", token);
      await initializeChat();
    } catch (error) {
      alert(error.message);
    }
  });

  logoutButton.addEventListener("click", () => {
    localStorage.removeItem("jwt_token");
    token = null;
    if (stompClient) stompClient.disconnect();

    authContainer.classList.remove("hidden");
    chatDashboard.classList.add("hidden");
  });

  // ===================================
  //  ۴. منطق اصلی برنامه چت
  // ===================================
  async function initializeChat() {
    authContainer.classList.add("hidden");
    chatDashboard.classList.remove("hidden");
    await loadUsers();
    connectToWebSocket();
  }

  async function loadUsers() {
    userListElement.innerHTML = "";
    try {
      const response = await fetch("/api/users", {
        headers: { Authorization: `Bearer ${token}` },
      });
      const data = await response.json();
      const users = data.otherUsers;

      users.forEach((user) => {
        const li = document.createElement("li");
        li.className = "user-item";
        li.dataset.userId = user.id;
        li.innerHTML = `<span>${user.displayName}</span>`;
        li.addEventListener("click", () => selectUserForChat(user));
        userListElement.appendChild(li);
      });
    } catch (error) {
      console.error("خطا در بارگذاری کاربران:", error);
    }
  }

  async function selectUserForChat(user) {
    selectedUserId = user.id;
    document
      .querySelectorAll(".user-item")
      .forEach((item) => item.classList.remove("active"));
    document
      .querySelector(`.user-item[data-user-id='${user.id}']`)
      .classList.add("active");

    chatHeader.textContent = `چت با ${user.displayName}`;
    messageArea.innerHTML = "";
    messageInputArea.classList.remove("hidden");

    try {
      const response = await fetch(`/messages/${selectedUserId}`, {
        headers: { Authorization: `Bearer ${token}` },
      });
      const messages = await response.json();
      const currentUserId = parseJwt(token).userId;
      messages.forEach((msg) =>
        displayMessage(msg, msg.senderId === currentUserId)
      );
    } catch (error) {
      console.error("خطا در دریافت تاریخچه چت:", error);
    }
  }



  function connectToWebSocket() {
    // اگر از قبل متصل هستیم، کاری انجام نده
    if (stompClient && stompClient.connected) {
      console.log("WebSocket is already connected.");
      return;
    }

    const socket = new SockJS("/ws");
    stompClient = Stomp.over(socket);

    stompClient.debug = null;

    const headers = {
      Authorization: `Bearer ${token}`,
    };

    stompClient.connect(
      headers,
      (frame) => {
        console.log("Connected to WebSocket:", frame);

        const loggedInUsername = parseJwt(token).sub; // .sub معمولاً نام کاربری است

        const privateQueueDestination = `/queue/messages-${loggedInUsername}`;

        console.log(
          `Subscribing to private destination: ${privateQueueDestination}`
        );

     
        stompClient.subscribe(privateQueueDestination, (message) => {
          console.log("Private message received!", message.body);

          const chatMessage = JSON.parse(message.body);

          if (
            selectedUserId &&
            chatMessage.senderId.toString() === selectedUserId.toString()
          ) {
            displayMessage(chatMessage, false); // isSentByMe = false
          } else {
            const userItem = document.querySelector(
              `.user-item[data-user-id='${chatMessage.senderId}']`
            );
            if (userItem) {
              userItem.classList.add("new-message");
            }
          }
        });
      },
      (error) => {
        console.error("WebSocket connection error:", error);
        // اینجا می‌توانید منطقی برای تلاش مجدد یا لاگ‌اوت کردن کاربر اضافه کنید
      }
    );
  }

  function sendMessage() {
    const content = messageInput.value.trim();
    if (content && stompClient && selectedUserId) {
      const senderId = parseJwt(token).userId;
      const chatMessage = { senderId, recipientId: selectedUserId, content };
      stompClient.send("/app/chat", {}, JSON.stringify(chatMessage));
      displayMessage(chatMessage, true);
      messageInput.value = "";
    }
  }

  function displayMessage(message, isSentByMe) {
    const bubble = document.createElement("div");
    bubble.className = "message-bubble " + (isSentByMe ? "sent" : "received");
    bubble.textContent = message.content;
    messageArea.appendChild(bubble);
    messageArea.scrollTop = messageArea.scrollHeight;
  }

  sendButton.addEventListener("click", sendMessage);
  messageInput.addEventListener("keypress", (e) => {
    if (e.key === "Enter") sendMessage();
  });

  function parseJwt(token) {
    try {
      return JSON.parse(atob(token.split(".")[1]));
    } catch (e) {
      return null;
    }
  }

  if (token) {
    initializeChat();
  }
});
