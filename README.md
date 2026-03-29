# 💬 Real-Time Chat Application (gRPC + Spring Boot + Kotlin)

## 🎥 Demo Preview(Short Video)

https://drive.google.com/file/d/1cA9V2fGYBFON_6YjLf3hGgczHbjNw9UH/view?usp=sharing

## 🚀 Overview

This project is a **real-time terminal-based chat application** built using:

* **Kotlin**
* **Spring Boot**
* **gRPC (Bidirectional Streaming)**
* **PostgreSQL**

It demonstrates how two users can communicate in real-time using a persistent connection powered by **gRPC streaming**.

---

## 🎯 Features

* 🔄 **Bidirectional Streaming (gRPC)**
  Enables real-time communication between client and server.

* 👥 **Two-User Chat System**
  Simple chat between two users (e.g., *Alice ↔ Bob*).

* ⚡ **Instant Messaging**
  Messages are delivered instantly without polling.

* 🧠 **Session-based Communication**
  Users join once and continue chatting without re-entering details.

* 🗄 **Database Persistence**
  All chat messages are stored in PostgreSQL.

* 💻 **Clean Terminal UI**
  Easy-to-use CLI interface with clear message formatting.

---

## 🧩 Tech Stack

| Layer         | Technology       |
| ------------- | ---------------- |
| Language      | Kotlin           |
| Backend       | Spring Boot      |
| Communication | gRPC (Streaming) |
| Database      | PostgreSQL       |
| Build Tool    | Maven            |

---

## 🏗 Architecture

```
Client (Alice)  ─────┐
                     ├── gRPC Server ─── PostgreSQL
Client (Bob)    ─────┘
```

* Each client maintains a **persistent stream connection**
* Server manages active users using in-memory observers
* Messages are routed in real-time

---

## 💻 Demo (Terminal Output)

### 🖥 User: Alice

```
👤 You are: alice
🤝 Connected to bob

➤ You: Hello
➤ You: How are you?

💬 bob: I am good!
```

---

### 🖥 User: Bob

```
👤 You are: bob
🤝 Connected to alice

💬 alice: Hello
💬 alice: How are you?

➤ You: I am good!
```

---

## ⚙️ Setup Instructions

### 1️ Clone the Repository

```
git clone <your-repo-url>
cd Chat-app
```

---

### 2 Start Server

```
cd server
./mvnw spring-boot:run
```

---

### 3 Start Clients (2 terminals)

```
cd client
./mvnw spring-boot:run
```

Run this in **two separate terminals**.
---

---

## 🧠 Key Learnings

* gRPC streaming vs REST APIs
* Real-time communication patterns
* Handling client-server streaming lifecycle
* Managing active connections using observers

---



Give it a ⭐ on GitHub and share it!
