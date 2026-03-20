# Changelog

All notable changes to this project are documented in this file.

## [v3.0.0] - 2026-03-20

### Summary
Third version of the Bank Account Registration project that migrates the app from XML bean wiring to annotation-based configuration.

### Highlights
- Replaced XML bean loading with package-based component scanning.
- Annotated the user and account classes as Spring components with the appropriate scopes.
- Preserved lifecycle behavior using `@PostConstruct` and `@PreDestroy`.
- Updated tests and documentation to reflect the annotation-based setup.

### Notes
This version keeps the same console registration flow while modernizing the Spring configuration style.

## [v2.0.0] - 2026-03-19

### Summary
Second version of the Bank Account Registration project that keeps the account-registration workflow from `v1` and adds custom Spring lifecycle callbacks for the user and account beans.

### Highlights
- Added `init()` callbacks for `myUser`, `currentAccount`, and `savingsAccount`.
- Added a `destroy()` callback for `myUser`.
- Updated Spring XML to use `init-method` and `destroy-method` attributes.
- Expanded tests and documentation to cover lifecycle behavior alongside the existing registration flow.

### Notes
This version focuses on Spring bean lifecycle management while preserving the user-facing account-registration behavior from `v1`.

## [v1.0.0] - 2026-03-19

### Summary
Initial version of the Bank Account Registration project built as a Java 17 console application with Spring XML bean configuration.

### Highlights
- Added user and account abstractions for current and savings account registration.
- Added Spring XML wiring for the user bean and prototype account beans.
- Added a console workflow for account creation and summary printing.
- Added tests for bean loading, account behavior, and workflow output.
- Added GitHub-ready documentation and changelog files.

### Notes
This version establishes the project as a compact bank-account registration demo suitable for GitHub and portfolio presentation.
