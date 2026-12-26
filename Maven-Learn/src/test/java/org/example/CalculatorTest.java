package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    @Test
    public void testAdd() {
//        Calculator calculator = new Calculator();
        int result = Calculator.add(1, 2);
        System.out.println(result);

    }


    @Test
    public void testAddWithassert() {
//        Calculator calculator = new Calculator();
        int result = Calculator.add(1, 2);
        //断言
        Assertions.assertEquals(3, result,"计算结果不正确");

    }
}
