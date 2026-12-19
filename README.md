# Day 2 Java Calculator

A small Java 17 console calculator built with Maven.

## Requirements

- JDK 17 or newer
- Maven 3.6 or newer

## Run

From the project root:

```shell
mvn compile
java -cp target/classes com.chatura.calculator.Main
```

Enter an expression using two numbers and one operator, for example `12 * 3`.
Supported operators are `+`, `-`, `*`, and `/`.

## Test

```shell
mvn test
```

The GitHub Actions workflow runs the Maven test suite on pushes and pull requests.
