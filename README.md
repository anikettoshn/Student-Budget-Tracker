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
  ```
* **Git** installed to clone the repository.

### Clone, Compile, and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/anikettoshn/Student-Budget-Tracker.git
   ```
2. Navigate into the project directory:
   ```bash
   cd Student-Budget-Tracker
   ```
3. Compile the Java source files:
   ```bash
   javac Main.java Expense.java ExpenseManager.java
   ```
4. Run the application:
   ```bash
   java Main
   ```

### Example Input and Output

```text
--- STUDENT BUDGET TRACKER ---
1. Add Expense
2. Calculate Total Spent and Remaining Budget
3. Display Expenses by Category
4. Exit
Enter your choice (1-4): 1
Date (YYYY-MM-DD, or press Enter for today): 2026-11-11
Description: Books
1. Food
2. Books
3. Housing
4. Transport
5. Other
Choose category (1-5 or name): 2
Amount ($): 56
Expense added and saved to CSV!

--- STUDENT BUDGET TRACKER ---
1. Add Expense
2. Calculate Total Spent and Remaining Budget
3. Display Expenses by Category
4. Exit
Enter your choice (1-4): 3

Select a category to display:
0. All Categories
1. Food
2. Books
3. Housing
4. Transport
5. Other
Choose option (0-5): 0

--- ALL EXPENSES ---
1. 2008-11-11 | Food | $500.00 | food bro
2. 2026-11-11 | Gifting | $200.00 | Birthday Gift
3. 2026-11-11 | Books | $56.00 | Books
```

## Roadmap

* [x] Interactive terminal menu for adding expenses, viewing budget summaries, and displaying expenses by category
* [x] Support for default categories (`Food`, `Books`, `Housing`, `Transport`) and custom categories under `Other`
* [x] USD (`$`) currency formatting across menus and output
* [x] Automatic sorting of expenses from highest to lowest amount
* [x] CSV persistence (`expenses.csv`) and monthly budget persistence (`budget.txt`)
* [ ] Edit or delete existing expenses from the menu
* [ ] Monthly and date-range spending breakdowns by category
* [ ] Expanded input validation for edge cases

## Demo

Watch the walkthrough video here: [Student Budget Tracker Demo Video](https://example.com/demo-video-placeholder)
