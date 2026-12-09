# DR704_SapnaShah_AutomationProject

## Automation Exercise Framework Project

This project is part of the Automation Testing 11.0 course (Batch DR704).

The project is created using Java and Selenium WebDriver to automate the Automation Exercise website.

## Tools Used
- Java
- Selenium WebDriver
- TestNG
- Cucumber
- Maven
- Apache POI
- Extent Reports

## Test Cases

**TestNG**
- T01 – Product search using Excel data
- T02 – Verify Blue Top product details
- T03 – Contact Us form
- T04 – Add products to cart and verify details

**Cucumber**
- B01 – Add Blue Top with quantity 2
- B02 – Remove product from cart
- B03 – Verify guest checkout prompt
- B04 – Register and place an order

## Test Data

Excel file: `src/test/resources/testdata/TestData.xlsx`

It contains three product search records: Blue Top, Men Tshirt and Sleeveless Dress.

## How to Run

Prerequisites: Java JDK 21, Maven and Chrome browser.

Run from the project root directory.

**Smoke Suite**
```bash
mvn clean test -Psmoke
```
Expected checks: 2

**Regression Suite**
```bash
mvn clean test -Pregression
```
Expected checks: 10

## Reports

Extent Reports are used for test results. Screenshots are captured for failed tests. Cucumber execution reports are also generated.

## Author
Sapna Shah