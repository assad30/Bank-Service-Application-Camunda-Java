# 🏦 Bank Service Application (Camunda + Spring Boot)

A **real-world banking workflow simulation** built using **Camunda BPMN**, **Spring Boot**, and **Java**.  
The system models end-to-end bank processes such as deposit opening, SMS verification, validation checks, and exception handling.

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot
- Camunda BPM (Process Engine)
- BPMN 2.0 (Workflow modeling)
- H2 Database (in-memory for testing)
- JUnit 5 (Integration Testing)
- Maven

---

## 📌 Key Features

### 🏦 Banking Workflow
- Deposit opening process
- Client validation (full & partial)
- Criminal check & police escalation flow
- SMS verification process
- Document preparation & contract signing
- Error handling using BPMN error events

### 🔁 Process Automation
- Camunda service tasks (Java Delegates)
- User tasks (interactive steps)
- Call activities (sub-processes)
- Gateways (decision logic)
- Event-driven flows (message & error events)

### 🧪 Testing
- Full end-to-end integration tests
- Camunda Process Engine assertions
- H2 in-memory DB for fast execution
- Coverage of success + failure scenarios

---

## 📂 Project Structure
