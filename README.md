# Bank Account Registration

Bank Account Registration is a Java 17 console application that lets a user register savings and current bank accounts. In `v3`, the project migrates from Spring XML bean wiring to annotation-based component scanning while keeping the lifecycle callbacks introduced in `v2`.

## GitHub Metadata

- Suggested repository description: `Java 17 Spring console app for registering savings and current bank accounts with Spring annotation-based wiring and lifecycle hooks.`
- Suggested topics: `java`, `java-17`, `spring-framework`, `spring`, `maven`, `xml-configuration`, `dependency-injection`, `junit5`, `oop`, `console-application`, `banking-system`, `learning-project`, `portfolio-project`

## Tech Stack

- Java 17
- Maven
- Spring Framework component scanning
- JUnit 5

## Project Overview

The application models a simple bank-account registration flow:

- `currentAccount` and `savingsAccount` implement the `Account` interface.
- `myUser` implements the `User` interface and stores the created accounts.
- `AccountRegistrationWorkflow` manages console interaction and validation.
- The application now uses Spring component scanning to discover the user bean and prototype account beans.

## Current Flow

1. The application starts in `BankAccountRegistrationApplication`.
2. Spring scans the `com.codingNinjas.Bank.Account.Registration` package for annotated beans.
3. The user enters their name.
4. The user chooses whether to add an account.
5. If yes, the user selects current or savings and provides an opening balance.
6. The account is added to the user profile.
7. The app repeats until the user stops adding accounts.
8. Spring lifecycle methods print bean creation and shutdown messages during the session.
9. The final account summary is printed.

## Flow Diagram

```mermaid
flowchart TD
    A["Start: BankAccountRegistrationApplication.main()"] --> B["Create annotation-based Spring context<br/>package scan"]
    B --> C["Run user bean init method"]
    C --> D["Prompt for user name"]
    D --> E["Show add-account menu"]
    E --> F{"Add account?"}
    F -->|"Yes"| G["Show account type menu"]
    F -->|"No"| K["Print account summary"]
    F -->|"Invalid"| L["Show invalid choice and retry"]
    L --> E
    G --> H["Create current or savings account bean<br/>and run account init method"]
    H --> I["Collect opening balance"]
    I --> J["Add account to user"]
    J --> E
    K --> M["Close context and run user destroy method"]
```

## How To Run

```bash
mvn test
mvn package
java -jar target/bank-account-registration-0.0.1-SNAPSHOT.jar
```

If you prefer the Maven Wrapper, use `mvnw.cmd` on Windows or `./mvnw` on Unix-like systems.

## Sample Output

```text
User bean has been instantiated and I'm the init() method
Welcome to Account Registration Application!
Please enter your name:
Do you want to add account
1. Yes
2. No
Please select the account type
1. Current
2. Savings
Current Account has been created I'm the init() method
Enter the opening balance
Hi Bipin, here is the list of your accounts:
Current Account with opening balance: 5000.0 Reference Id: @...
User bean has been closed and I'm the destroy() method
```

## Known Limitations

- The application is console-based and does not expose a REST API.
- Registered accounts are stored only for the current runtime.
- There is no persistence, account number generation, or transaction history.

## Why This Repo Exists

This repository is intended as a learning and portfolio project that shows:

- interface-based design
- Spring annotation-based bean wiring
- prototype bean usage
- console workflow handling
- automated tests for wiring and account registration flow
- bean lifecycle callbacks with `@PostConstruct` and `@PreDestroy`
