package com.example.CalculatorBasic;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DisplayName("Test Math operations in Calculator class")
class CalculatorBasicApplicationTests {
	Calculator calculator;

	/*
	 Naming convention:
	 test<System under test>_<Condition or state change>_<Expected Result>

	 Test Method Code structure:
	 Arrange -> Act -> Assert
	 */

	@BeforeAll
    static void setup(){
		System.out.println("Executing @BeforeAll method");

	}

	@AfterAll
	static void cleanup(){
		System.out.println("Executing @AfterAll method");
	}

	@BeforeEach
	void beforeEachTestMethod(){
		calculator = new Calculator();
		System.out.println("Executing @BeforeEach method");
	}

	@AfterEach
	void afterEachTestMethod(){
		System.out.println("Executing @AfterEach method");
	}

	@DisplayName("Test 4/2 == 2")
	@Test
	void testIntegerDivision_WhenFourIsDividedByTwo_ShouldReturnTwo() {
		System.out.println("Executing 4 / 2 == 2");
		//Arrange //Given
		int dividend = 4;
		int divisor = 2;
		int expectedResult = 2;

		//Act //When
		int actualResult = calculator.integerDivision(dividend, divisor);

		//Assert //Then
		assertEquals(expectedResult, actualResult, "4 / 2 == 2");

	}
	@DisplayName("Division by zero")
	@Test
	void testIntegerDivision_WhenDividendIsDividedByZero_ShouldThrowArithmeticException(){
		System.out.println("Executing Division by zero test");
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

	@DisplayName("Test 4-2 == 2")
	@Test
	void testIntegerSubtraction_WhenFourIsSubtractedByTwo_ShouldReturnTwo(){
		System.out.println("Executing 4 - 2 == 2");

		//Arrange //Given
		int a = 4;
		int b = 2;
		int expectedResult = 2;

		//Act //When
		int actualResult = calculator.integerSubtraction(a, b);

		//Assert //Then
		assertEquals(expectedResult, actualResult, "4 - 2 == 2");
	}


}
