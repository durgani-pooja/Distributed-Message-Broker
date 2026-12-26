# Distributed Message Broker

A Java-based distributed messaging system designed to enable asynchronous communication between producers and consumers using message queues, multithreading, and persistent storage.

## Overview

The **Distributed Message Broker** is a backend engineering project that demonstrates core messaging system concepts. It allows multiple producers to publish messages and multiple consumers to process them concurrently.

The system uses an in-memory blocking queue for message delivery and MySQL for message persistence and processing status tracking.

It also implements acknowledgement (ACK) handling and a retry mechanism to improve message processing reliability.

## Features

- **Message Publishing:** Producers publish messages to the broker.
- **Concurrent Processing:** Multiple consumers process messages using Java multithreading.
- **Thread-Safe Queue:** Uses Java's `BlockingQueue` for safe communication between threads.
- **Database Persistence:** Stores messages and their processing status in MySQL.
- **Message Acknowledgement (ACK):** Marks successfully processed messages as `PROCESSED`.
- **Retry Mechanism:** Retries failed messages up to a configured limit.
- **Retry Tracking:** Maintains retry counts for individual messages.
- **Unique Message IDs:** Generates UUIDs to identify messages.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Core application development |
| Maven | Dependency and build management |
| MySQL | Persistent message storage |
| JDBC | Database connectivity |
| Java Concurrency API | Multithreading and blocking queues |
| Git & GitHub | Version control |

## Architecture

```text
          PRODUCER 1
               |
          PRODUCER 2
               |
          PRODUCER 3
               |
               v
      +-------------------+
      |   MESSAGE BROKER  |
      |                   |
      |   BlockingQueue   |
      +-------------------+
               |
               v
      +-------------------+
      |     CONSUMERS     |
      |                   |
      |  Consumer 1       |
      |  Consumer 2       |
      +-------------------+
               |
        +------+------+
        |             |
        v             v
   Successful      Failed
   Processing      Processing
        |             |
        v             v
      ACK          RETRY
        |             |
        v             v
    PROCESSED      Re-queue
        |
        v
   +------------------+
   |   MySQL Database |
   |                  |
   |   Message Data   |
   |   Status         |
   |   Retry Count    |
   +------------------+
```

## Project Structure

```text
Distributed-Message-Broker/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── broker/
│                   ├── Main.java
│                   ├── Message.java
│                   ├── MessageQueue.java
│                   ├── Producer.java
│                   ├── Consumer.java
│                   ├── MessageRepository.java
│                   └── DatabaseConnection.java
│
├── pom.xml
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE message_broker_db;

USE message_broker_db;

CREATE TABLE messages (
    id VARCHAR(36) PRIMARY KEY,
    content TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) DEFAULT 'PENDING',
    retry_count INT DEFAULT 0
);
```

## Environment Variables

Configure the following environment variables before running the application:

| Variable | Description |
|---|---|
| `DB_URL` | MySQL database connection URL |
| `DB_USER` | MySQL username |
| `DB_PASSWORD` | MySQL password |

Default database URL:

```text
jdbc:mysql://localhost:3306/message_broker_db
```

Never commit database passwords or other sensitive credentials to GitHub.

## Getting Started

### Prerequisites

- Java JDK 25
- Apache Maven
- MySQL Server
- Git

### 1. Clone the repository

```bash
git clone https://github.com/durgani-pooja/Distributed-Message-Broker.git
```

### 2. Navigate to the project directory

```bash
cd Distributed-Message-Broker
```

### 3. Configure database credentials

Set the required environment variables for your operating system.

For Windows PowerShell:

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "your_mysql_password"
```

### 4. Build the project

```bash
mvn clean compile
```

### 5. Run the application

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=com.broker.Main"
```

## Message Processing Workflow

1. A producer creates a message with a unique identifier.
2. The broker stores the message in MySQL.
3. The message is added to the blocking queue.
4. A consumer retrieves the message.
5. The consumer processes the message.
6. On successful processing, the broker receives an ACK and updates the database status to `PROCESSED`.
7. On simulated processing failure, the broker increments the retry count and requeues the message, up to the configured retry limit.

## Reliability Implementation

The project currently demonstrates:

- Explicit message acknowledgement.
- Retry handling for simulated processing failures.
- Retry count persistence in MySQL.
- Concurrent message processing.

**Current limitations:** The message queue is in-memory, so queued messages are not recovered automatically after an application restart. Retry attempt tracking is currently in-memory, and messages exceeding the retry limit are logged rather than persisted in a Dead Letter Queue. These are planned improvements.

## Future Enhancements

- Dead Letter Queue (DLQ) for messages that exceed retry limits.
- Persistent message recovery after broker restart.
- Duplicate message detection and idempotent processing.
- REST API for publishing and consuming messages.
- Improved failure handling and delivery guarantees.
- Docker-based deployment.
- Monitoring and performance metrics.

## Learning Outcomes

This project explores practical backend engineering concepts, including:

- Producer-consumer architecture.
- Java multithreading and synchronization.
- Thread-safe data structures.
- JDBC and relational database integration.
- Message acknowledgement and retry handling.
- Exception handling and fault tolerance.
- Maven-based project management.

## Author

**Pooja Durgani**

GitHub: [@durgani-pooja](https://github.com/durgani-pooja)
working image<img width="1536" height="1024" alt="image" src="https://github.com/user-attachments/assets/928ccf8e-a7e8-4eec-b7e2-de8a895a06de" />
