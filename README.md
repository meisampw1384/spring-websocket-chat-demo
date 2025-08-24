# ⚡ Spring WebSocket Chat Demo

<div align="center">

[![GitHub stars](https://img.shields.io/github/stars/meisampw1384/spring-websocket-chat-demo?style=for-the-badge)](https://github.com/meisampw1384/spring-websocket-chat-demo/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/meisampw1384/spring-websocket-chat-demo?style=for-the-badge)](https://github.com/meisampw1384/spring-websocket-chat-demo/network)
[![GitHub issues](https://img.shields.io/github/issues/meisampw1384/spring-websocket-chat-demo?style=for-the-badge)](https://github.com/meisampw1384/spring-websocket-chat-demo/issues)
[![GitHub license](https://img.shields.io/github/license/meisampw1384/spring-websocket-chat-demo?style=for-the-badge)](LICENSE)

**A real-time chat application built with Spring Boot, WebSocket, and STOMP.**

</div>

## 📖 Overview

This project demonstrates a simple, real-time chat application using Spring Boot for the backend and WebSocket technology with STOMP for communication.  It's designed as a learning resource for developers interested in building real-time features into their Spring applications.  The application allows users to send and receive messages instantaneously.

## ✨ Features

- Real-time message broadcasting using WebSockets and STOMP.
- Simple user interface (further development needed for a production-ready UI).
- Basic message handling and display.


## 🛠️ Tech Stack

- **Backend:**
    - [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-61DAFB?style=for-the-badge&logo=spring)](https://spring.io/)
    - [![Java](https://img.shields.io/badge/java-%23ED8B00?style=for-the-badge&logo=java)](https://www.java.com/)
    - [![WebSocket](https://img.shields.io/badge/WebSocket-007bff?style=for-the-badge&logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciIHdpZHRoPSI1MCUiIGhlaWdodD0iNTAlIj48L3N2Zz4=)](https://developer.mozilla.org/en-US/docs/Web/API/WebSocket)
    - [![STOMP](https://img.shields.io/badge/STOMP-007bff?style=for-the-badge)](https://stomp.github.io/)


## 🚀 Quick Start

### Prerequisites

- Java Development Kit (JDK) 17 or higher.
- Maven 3.8 or higher.

### Installation

1. **Clone the repository:**
   ```bash
   git clone https://github.com/meisampw1384/spring-websocket-chat-demo.git
   cd spring-websocket-chat-demo
   ```

2. **Build the project:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Open your browser:**  A simple UI will be available (Further development needed).  You will need to implement a proper frontend for a functional application.


## 📁 Project Structure

```
spring-websocket-chat-demo/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── example/
│                   └── websocket/
│                       ├── ChatController.java
│                       ├── ChatMessage.java
│                       └── WebSocketConfig.java
└── pom.xml
```

## ⚙️ Configuration

The application uses Spring Boot's auto-configuration capabilities.  No additional configuration is required for basic functionality.

## 🤝 Contributing

Contributions are welcome!  Please open an issue to discuss potential improvements or bug fixes.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.