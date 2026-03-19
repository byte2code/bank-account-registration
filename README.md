# Bank Account Registration

Bank Account Registration is a Java 17 console application that uses Spring XML bean configuration to let a user register savings and current bank accounts.

## GitHub Metadata

- Suggested repository description: `Java 17 Spring console app for registering savings and current bank accounts using XML-based dependency injection.`
- Suggested topics: `java`, `java-17`, `spring-framework`, `spring`, `maven`, `xml-configuration`, `dependency-injection`, `junit5`, `oop`, `console-application`, `banking-system`, `learning-project`, `portfolio-project`

## Tech Stack

- Java 17
- Maven
- Spring Framework XML configuration
- JUnit 5

## Project Overview

The application models a simple bank-account registration flow:

- `currentAccount` and `savingsAccount` implement the `Account` interface.
- `myUser` implements the `User` interface and stores the created accounts.
- `AccountRegistrationWorkflow` manages console interaction and validation.
- `ApplicationContext.xml` wires the user bean and prototype account beans.

## Current Flow

1. The application starts in `BankAccountRegistrationApplication`.
2. Spring loads `ApplicationContext.xml`.
3. The user enters their name.
4. The user chooses whether to add an account.
5. If yes, the user selects current or savings and provides an opening balance.
6. The account is added to the user profile.
7. The app repeats until the user stops adding accounts.
8. The final account summary is printed.

## Flow Diagram

```mermaid
flowchart TD
    A["Start: BankAccountRegistrationApplication.main()"] --> B["Load Spring XML context<br/>ApplicationContext.xml"]
    B --> C["Prompt for user name"]
    C --> D["Show add-account menu"]
    D --> E{"Add account?"}
    E -->|"Yes"| F["Show account type menu"]
    E -->|"No"| J["Print account summary"]
    E -->|"Invalid"| K["Show invalid choice and retry"]
    K --> D
    F --> G["Create current or savings account bean"]
    G --> H["Collect opening balance"]
    H --> I["Add account to user"]
    I --> D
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
Welcome to Account Registration Application!
Please enter your name:
Do you want to add account
1. Yes
2. No
Please select the account type
1. Current
2. Savings
Enter the opening balance
Hi Bipin, here is the list of your accounts:
Current Account with opening balance: 5000.0 Reference Id: @...
```

## Known Limitations

- The application is console-based and does not expose a REST API.
- Registered accounts are stored only for the current runtime.
- There is no persistence, account number generation, or transaction history.

## Why This Repo Exists

This repository is intended as a learning and portfolio project that shows:

- interface-based design
- Spring XML bean wiring
- prototype bean usage
- console workflow handling
- automated tests for wiring and account registration flow
