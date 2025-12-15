# DemoQA Test Automation (Selenium + Cucumber)

This project contains an automated UI test suite for **DemoQA** using **Java**, **Selenium WebDriver**, **Cucumber (BDD)**, and **JUnit**.
Tests follow the Page Object Model and reusable step definitions.

## Tech Stack
- Java (JDK 8+ or 11+)
- Maven
- Selenium WebDriver
- Cucumber + JUnit
- Browser drivers (ChromeDriver/EdgeDriver/GeckoDriver)

## Project Structure
src/test/java
 ├── stepDefinitions/   # Cucumber step classes
 ├── pages/             # Page Object classes
 └── testRunner/        # Cucumber/JUnit runner

## Running Tests
From the project root:

```
mvn clean test
```

You may also run the Cucumber runner from IntelliJ IDEA.

## Adding New Tests
1. Create or update a `.feature` file.
2. Implement step definitions in `stepDefinitions/`.
3. Add methods/selectors in the corresponding Page Object.
4. Run `mvn test`.

## Notes
- `Hooks` manages browser setup and teardown.
- Some steps use JavaScript to remove UI banners that block elements.

## Requirements
- Java + Maven installed
- A supported browser
- Matching WebDriver (or WebDriverManager configured)

## Contact
For questions or issues, share details with your QA/Dev team.
