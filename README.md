# TELOS — Making procrastination seem uncool again

**A group-based productivity application built with Java Swing, JDBC, and SQLite.**

TELOS is a desktop productivity application designed to make task management more engaging through group challenges, peer verification, and an XP-based leaderboard.

Instead of simply tracking completed tasks, TELOS encourages users to stay accountable, collaborate with others, and build consistent productivity habits.

## Features

- **User Authentication** — Register and log in to personal accounts.
- **Group Challenges** — Create and participate in productivity challenges.
- **Task Management** — Create, assign, update, and track tasks.
- **Peer Verification** — Allow group members to review completed tasks.
- **XP System** — Earn experience points for approved tasks.
- **Leaderboard** — Compare progress and rankings among participants.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Desktop user interface |
| JDBC | Java-database connectivity |
| SQLite | Relational database |
| SQL | Database operations |


## Project Structure

```text
TELOS/
│
├── src/
│   └── telos/
│       ├── database/
│       ├── model/
│       ├── dao/
│       ├── service/
│       └── view/
│
├── lib/
├── database/
│   └── telos.db
│
├── README.md
└── .gitignore
```

## Database Design

The initial database design consists of seven core tables:

| Table | Description |
|---|---|
| users | Stores user information |
| groups | Stores productivity groups |
| group_members | Manages group membership |
| challenges | Stores group challenges |
| challenge_members | Tracks challenge participants |
| tasks | Stores assigned tasks |
| task_verifications | Manages peer verification |

## Getting Started

### Prerequisites

- Java JDK 17 or later
- SQLite JDBC Driver
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/YOUR-USERNAME/TELOS.git
```

**2. Open the project**

Import the project into your preferred Java IDE.

**3. Add SQLite JDBC**

Download the SQLite JDBC driver from:

https://github.com/xerial/sqlite-jdbc

Add the JAR file to your project's libraries or dependencies.

**4. Run the application**

Run the `Main.java` file to launch TELOS.

The application will initialize its SQLite database when configured to do so.

## Development Roadmap

- [ ] Database setup and JDBC connection
- [ ] User registration and login
- [ ] Group management
- [ ] Challenge creation and participation
- [ ] Task management
- [ ] Peer verification
- [ ] XP calculation system
- [ ] Leaderboard
- [ ] UI integration and testing

## Academic Project

TELOS is being developed as an Object-Oriented Programming (OOP) course project by a two-member team.

The project focuses on applying object-oriented programming principles, database connectivity, CRUD operations, and desktop application development.

## Team

**Developed by:**
- Tasnim Ahmed Sania
- Tahfimul Islam Rafi

---
