package com.example.CalculatorBasic;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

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

	public static Stream<Arguments> testIntegerSubtraction() {
		return Stream.of(
				Arguments.of(33, 1, 32),
				Arguments.of(23, 1, 22)
				);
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

	@ParameterizedTest
	@ValueSource(strings = {"Rick" , "Morty"})
	void valueSourceDemonstartion(String firstName){
		System.out.println(firstName);
		assertNotNull(firstName);
	}

	@DisplayName("Test integer subtraction")
	@ParameterizedTest
//	@MethodSource()
//	@CsvSource( {"33, 3 , 30" ,
//			"20, 3, 17"})

	@CsvFileSource(resources = "/integerSubtraction.csv")
	void testIntegerSubtraction(int a ,int b ,int expectedResult){
		System.out.println("Executing " +  a + " - " + b + " = " + expectedResult);

		//Arrange //Given


		//Act //When
		int actualResult = calculator.integerSubtraction(a, b);

		//Assert //Then
		assertEquals(expectedResult, actualResult, "4 - 2 == 2");
	}

	@DisplayName("Test square root of -2")
	@Test
	void testIntegerSquareRoot_WhenMinusTwo_Should_ThrowIllegalArgumentException(){
		System.out.println("Executing square root of -2");

		//Arrange
		int num = -2;
		String expectedMessage = "Cannot find square root of negative numbers";

		//Act and Assert
		IllegalArgumentException actualException = assertThrows(IllegalArgumentException.class, () -> {
					calculator.findSquareRoot(num);
				}, "Square of negative number should throw illegal argument exception");

		assertEquals(expectedMessage, actualException.getMessage(), "Unexpected Error msg");

	}


}
