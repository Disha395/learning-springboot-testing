package com.example.CalculatorBasic;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


class CalculatorBasicApplicationTests {

	@Test
	void integerDivision() {
		Calculator calculator = new Calculator();
		int result = calculator.integerDivision(4, 2);
		assertEquals(2, result, "4 / 2 == 2");

	}

	@Test
	void integerSubtraction(){
		Calculator calculator = new Calculator();
		int result = calculator.integerSubtraction(4, 2);
		assertEquals(2, result, "4 - 2 == 2");
	}


}
