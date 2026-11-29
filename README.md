# Student Budget Tracker

A terminal-based Java application that helps students log expenses in USD ($), manage a monthly budget, filter spending by category, and persist data in CSV and text files.

## The Problem

College students regularly juggle tuition, books, housing, food, and transportation while working with tight monthly budgets. Heavy finance apps can add unnecessary clutter, and manual spreadsheets take extra setup time. This project's aim is to give students a fast, straightforward command-line tool to record expenses in USD ($), view total spending, and check their remaining budget at a glance.

## How It Works

When the program starts, `ExpenseManager` loads the saved monthly budget from `budget.txt` (defaulting to `$1,000.00` if no budget file exists yet) and loads existing expense records from `expenses.csv` (creating a starter CSV with headers if none exists). `Main` runs an interactive menu loop where users can add an expense (with date, description, default or custom category, and USD amount), view or update their monthly budget and see total spent versus remaining budget, or display expenses across all categories or a specific category. Expenses are sorted from highest to lowest amount and automatically written back to `expenses.csv`.

![System Architecture Diagram](Untitled%20Diagram.drawio.png)

## Tech Stack

* **Language:** Java (`java.time`, `java.util`, `java.text`, `java.io`)
* **Libraries / Standard APIs:** `Scanner`, `ArrayList`, `Collections`, `LocalDate`, `NumberFormat` (`Locale.US`), `FileWriter`, `BufferedReader`, `FileReader`, `File`
* **External Tools:** Git & GitHub, Visual Studio Code, draw.io
* **Data Storage:** Local CSV (`expenses.csv`) for expense records and plain text (`budget.txt`) for monthly budget persistence

## Setup & Usage

### Prerequisites

* **Java Development Kit (JDK)** (JDK 17 or newer recommended) installed and available on your `PATH`. Verify with:
  ```bash
  java -version
  javac -version
