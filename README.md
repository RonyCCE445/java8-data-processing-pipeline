# Java 8 Data Processing Pipeline

A clean and modular Java 8 console application that reads transaction data from a CSV file, validates records, processes them using Java 8 Streams, and generates a detailed transaction summary report.

This project was built to demonstrate clean architecture, Java 8 functional programming, immutable object design, and batch-processing concepts without relying on external frameworks.

---

## Features

- Read transactions from a CSV file
- Validate each record
- Skip invalid records without terminating execution
- Store parsing errors for reporting
- Process data using Java 8 Streams
- Generate daily, monthly, and category-wise summaries
- Identify highest and lowest transactions
- Calculate total revenue and average transaction amount
- Generate a formatted summary report
- Clean object-oriented architecture
- Exception handling and defensive programming

---

## Technologies Used

- Java 8
- Java Streams API
- Lambda Expressions
- Method References
- Collections Framework
- File I/O
- Exception Handling
- Object-Oriented Programming

---

## Project Architecture

```text
                User
                  │
                  ▼
             Main.java
                  │
                  ▼
             CsvReader
                  │
                  ▼
          CsvReadResult
                  │
                  ▼
      TransactionProcessor
                  │
                  ▼
             ReportData
                  │
                  ▼
         ReportGenerator
                  │
                  ▼
       summary_report.txt
```

---

## Project Structure

```text
java8-data-processing-pipeline
│
├── src
│   ├── Main.java
│   ├── CsvReader.java
│   ├── CsvReadResult.java
│   ├── CsvError.java
│   ├── Transaction.java
│   ├── Summary.java
│   ├── TransactionProcessor.java
│   ├── ReportData.java
│   └── ReportGenerator.java
│
├── sample_data
│   └── sample_transactions.csv
│
├── sample_output
│   └── summary_report.txt
│
├── docs
│   └── ProjectDocumentation.md
│
├── .gitignore
└── README.md
```

---

## Design Principles

- Single Responsibility Principle (SRP)
- Immutable Domain Objects
- Defensive Copying
- Read-only Collections
- Separation of Concerns
- Hybrid Java 8 Streams + Traditional Loops for readability

---

## Java 8 Concepts Demonstrated

- Streams
- Lambda Expressions
- Method References
- Stream Operations
  - `stream()`
  - `mapToDouble()`
  - `sum()`
  - `average()`
  - `max()`
  - `min()`
  - `collect()`
- `Collectors.groupingBy()`

---

## Report Contents

The generated report includes:

- File Processing Summary
- Overall Statistics
- Highest Transaction
- Lowest Transaction
- Daily Summary
- Monthly Summary
- Category Summary
- Invalid Records

---

## Sample Workflow

```text
CSV File
    │
    ▼
Read CSV
    │
    ▼
Validate Records
    │
    ▼
Create Transaction Objects
    │
    ▼
Process Using Java Streams
    │
    ▼
Generate ReportData
    │
    ▼
Write summary_report.txt
```

---

## How to Run

1. Clone the repository

```bash
git clone https://github.com/RonyCCE445/java8-data-processing-pipeline.git
```

2. Open the project in IntelliJ IDEA (or any Java IDE).

3. Run `Main.java`.

4. Enter the CSV file path when prompted.

5. The application generates:

```text
summary_report.txt
```

---

## Skills Demonstrated

- Core Java
- Java 8 Functional Programming
- Object-Oriented Design
- Clean Architecture
- File Handling
- Collections Framework
- Exception Handling
- Batch Processing
- Software Design Principles

---

## Future Improvements

- JUnit Test Cases
- Maven Build
- Logging Framework
- JSON Report Export
- JDBC Integration
- Spring Boot REST API

---

## Author

**Koustav Chakraborty**

Backend Java Developer | AI & NLP Enthusiast

GitHub: https://github.com/RonyCCE445

---

## License

This project is licensed under the MIT License.
