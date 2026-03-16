package com.example.CalculatorBasic;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DemoRepeatedTest {
    Calculator calculator;
    @BeforeEach
    void beforeEachTestMethod(){
        calculator = new Calculator();
        System.out.println("Executing @BeforeEach method");
    }

    @DisplayName("Division by zero")
    @RepeatedTest(value = 3, name = "{displayName}, Repetition {currentRepetition} of " + "{totalRepetitions}")
    void testIntegerDivision_WhenDividendIsDividedByZero_ShouldThrowArithmeticException(
            RepetitionInfo repetitionInfo, TestInfo testInfo
    ){
        System.out.println("Running " + testInfo.getTestMethod().get().getName());
        System.out.println("Executing Division by zero test");
        System.out.println("Repetition : " + repetitionInfo.getCurrentRepetition() + " of " + repetitionInfo.getTotalRepetitions());
        //Arrange
        int dividend = 4;
        int divisor = 0;
        String expectedException = "/ by zero";

        //Act and Assert
        ArithmeticException actualException = assertThrows(ArithmeticException.class, () -> {
            calculator.integerDivision(dividend, divisor);

        }, "Divison by zero should have thrown an Arithmetic Exception");


        assertEquals(expectedException, actualException.getMessage(), "Unexpected Error Message");

    }
}
