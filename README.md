
# AnoQuiz

**A minimal, interactive quiz game built with Java.**

A lightweight command-line application that challenges your knowledge through multiple-choice questions, validates responses, and tracks your score.

Part of the [Anovid](https://anovid.com) ecosystem.

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![CLI](https://img.shields.io/badge/Interface-CLI-18181B?style=flat-square)
![Status](https://img.shields.io/badge/Status-In%20Development-18181B?style=flat-square)

---

## Preview

```text
================
    ANOQUIZ
================

Enter your name:
Alex

Welcome Alex!
Answer the following questions.

What executes Java Bytecode?

A: JDK
B: JVM
C: Compiler
D: IDE

Enter your choice(A/B/C/D)
B

CORRECT

...

=== GAME OVER ===
Player: Alex
Final Score: 4/4

Congratulations! Perfect score!
```

## Features

- **Interactive gameplay** — Answer multiple-choice questions directly from your terminal.
- **Instant feedback** — Receive immediate feedback for every response.
- **Input validation** — Invalid inputs are rejected and prompted again.
- **Dynamic question bank** — Add questions without changing the quiz execution logic.
- **Score tracking** — Track correct answers and view your final result.
- **Object-oriented design** — Each question encapsulates its text, options, and correct answer.

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Git
- Any terminal or Java-compatible IDE

### Installation

Clone the repository:

```bash
git clone https://github.com/pratik20gb/AnoQuiz.git
cd AnoQuiz
```

Compile:

```bash
javac Main.java Questions.java
```

Run:

```bash
java Main
```

## Project Structure

```text
AnoQuiz/
├── Main.java          # Application entry point and quiz logic
├── Questions.java     # Question model
├── .gitignore
└── README.md
```

## How It Works

AnoQuiz follows a simple object-oriented design.

1. The application initializes a collection of `Questions` objects.
2. Each object stores the question, answer choices, and correct answer.
3. The quiz engine iterates through the question bank.
4. User input is validated before evaluating the answer.
5. Correct responses earn points.
6. The final score is displayed when the quiz ends.

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Application logic |
| Java Collections | Question management |
| Java Scanner | Terminal input |
| Git | Version control |

## Roadmap

- [x] Interactive CLI quiz
- [x] Dynamic question bank
- [x] Input validation
- [x] Score calculation
- [x] Persistent leaderboard
- [x] Automated tests
- [X] Web Server

## License

No license has been specified yet.

---

<div align="center">

**Built as part of the Anovid project ecosystem.**

[Portfolio](https://pratikraj.website) · [GitHub](https://github.com/pratik20gb)

</div>
