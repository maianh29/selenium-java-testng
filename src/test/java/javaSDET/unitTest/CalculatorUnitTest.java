package javaSDET.unitTest;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatorUnitTest {

    @Test(description = "Test addition of two positive numbers")
    void testAddPositiveNumbers() {
        Calculator calculator = new Calculator();
        int result = calculator.add(5, 3);
        Assert.assertEquals(8,result,"5 + 3 should equal 8");
    }

    @Test(description = "Test addition with a negative number")
    void testAddNegativeNumber() {
        Calculator calculator = new Calculator();
        int result = calculator.add(10, -5);
        Assert.assertEquals(5,result,"10 + (-5) should equal 5");
    }

    @Test(description = "Test subtraction of two numbers")
    void testSubtract() {
        Calculator calculator = new Calculator();
        int result = calculator.subtract(10, 4);
        Assert.assertEquals(6,result,"10 - 4 should equal 6");
    }

    @Test(description = "Test successful of division")
    void testDivide() {
        Calculator calculator = new Calculator();
        double result = calculator.divide(10.0, 2.0);
        Assert.assertEquals(5.0,result,0.001,"10.0 / 2.0 should equal 5.0");
    }
}
