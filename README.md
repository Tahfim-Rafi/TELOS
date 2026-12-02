# TELOS
### Making procrastination seem uncool again.

**A gamified personal productivity application built with Java Swing, JDBC, and SQLite.**

TELOS is a desktop productivity application designed to make task management more engaging through productivity challenges, experience points (XP), and a competitive leaderboard.

The idea is simple: turn everyday productivity into something rewarding. Users can manage personal tasks, participate in challenges, earn XP, and track their progress against other users.

## Features

- **User Authentication** — Register and log in to personal accounts.
- **Task Management** — Create, update, delete, and track personal tasks.
- **Productivity Challenges** — Participate in predefined challenges and track progress.
- **XP & Reward System** — Earn experience points by completing tasks and challenges.
- **Leaderboard** — Compare XP and rankings with other TELOS users.
- **Personal Dashboard** — Get an overview of tasks, challenges, and productivity progress.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Java Swing | Desktop user interface |
| JDBC | Java-database connectivity |
| SQLite | Relational database |
| SQL | Database operations |

## Architecture

TELOS follows a layered architecture to maintain separation of concerns and make the application easier to develop and maintain.

```text
TELOS
│
├── Presentation Layer
│   └── Java Swing
│
├── Business Logic Layer
│   └── Service Classes
│
├── Data Access Layer
│   └── DAO Classes
│
└── Database Layer
    └── JDBC + SQLite
```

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

The initial database design consists of four core tables:

| Table | Description |
|---|---|
| `users` | Stores user accounts and total XP |
| `tasks` | Stores personal tasks and their completion status |
| `challenges` | Stores available productivity challenges |
| `user_challenges` | Tracks user participation and challenge progress |

The leaderboard is generated dynamically using users' accumulated XP.

## Application Workflow

1. **Register / Login** — Users create an account or log in.
2. **Dashboard** — View personal productivity statistics.
3. **Manage Tasks** — Create, update, and complete tasks.
4. **Explore Challenges** — Join available productivity challenges.
5. **Earn XP** — Receive XP for completing eligible tasks and challenges.
6. **Leaderboard** — View rankings based on accumulated XP.

## Getting Started

### Prerequisites

- Java JDK 17 or later
- SQLite JDBC Driver
- An IDE such as IntelliJ IDEA, Eclipse, or VS Code

### Installation

**1. Clone the repository**

```bash
git clone https://github.com/Tahfim-Rafi/TELOS.git
```

**2. Open the project**

Import the project into your preferred Java IDE.

**3. Add SQLite JDBC**

Download the SQLite JDBC driver from:

https://github.com/xerial/sqlite-jdbc

Add the downloaded JAR file to your project's libraries or dependencies.

**4. Run the application**

Run `Main.java` to launch TELOS.

The application initializes its SQLite database when configured to do so.

## Development Roadmap

- [ ] Project setup and SQLite database connection
- [ ] Database schema and initialization
- [ ] User registration and authentication
- [ ] Personal task management
- [ ] Productivity challenges
- [ ] XP and reward system
- [ ] Dynamic leaderboard
- [ ] Dashboard and UI integration
- [ ] Testing and debugging

## Academic Project

TELOS is being developed as an Object-Oriented Programming (OOP) course project by a two-member team.

The project focuses on applying object-oriented programming principles, Java Swing, JDBC, database connectivity, and CRUD operations in a practical desktop application.

## Team

**Developed by:**
- Tasnim Ahmed Sania
- Tahfimul Islam Rafi
  

---

*Making procrastination seem uncool again.*
