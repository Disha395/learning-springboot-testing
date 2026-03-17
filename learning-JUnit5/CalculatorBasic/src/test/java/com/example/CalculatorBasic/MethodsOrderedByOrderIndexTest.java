package com.example.CalculatorBasic;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//PER_CLASS share same class instance normally share no same instance
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class MethodsOrderedByOrderIndexTest {

    StringBuilder completed = new StringBuilder("");

    @AfterEach
    void afterEach(){
        System.out.println(completed);
    }

    @Order(1)
    @Test
    void testA(){
        completed.append("1");
        System.out.println("Running test A");
    }
    @Order(2)
    @Test
    void testB(){

        completed.append("2");
        System.out.println("Running test B");
    }

    @Order(3)
    @Test
    void testD(){

        completed.append("3");
        System.out.println("Running test D");
    }

    @Order(4)
    @Test
    void testC(){

        completed.append("4");
        System.out.println("Running test C");
    }
}
