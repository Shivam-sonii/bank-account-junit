# Bank Account Unit Testing with JUnit 5

## Project Title & Goal
This project validates the core functionality of a BankAccount class by writing and executing unit tests using JUnit 5.

## Setup Instructions
1. Make sure Java (JDK 8 or higher) and Maven are installed.
2. Open a terminal in the project root directory.
3. Run the following command to execute the tests:

   mvn test

## The Logic (How you thought)
I chose a unit testing approach using JUnit 5 because it is the industry-standard framework for testing Java applications and clearly demonstrates testing fundamentals.

I focused on testing the most critical behaviors of the BankAccount class:
- Ensuring a valid deposit increases the balance correctly.
- Verifying that withdrawing more than the available balance throws an error/exception.
- Confirming that a newly created account starts with a zero balance.

The hardest part was correctly testing exception behavior and validating the error message. I solved this by using JUnit 5’s assertThrows method to capture and assert the expected exception.

## Output Screenshots
Below are the screenshots proving that all JUnit tests ran successfully:

### JUnit Test Runner
![JUnit Results](screenshots/test_results.png)

### Maven Test Execution
![Maven Test Success](screenshots/build_success.png)

## Future Improvements
If I had two more days, I would add parameterized tests, increase edge case coverage, and integrate test reports for better readability.
