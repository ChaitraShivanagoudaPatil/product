package com.chaitrapatil.product_service.junitTest;

import com.chaitrapatil.product_service.controller.ProductController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private Calculator calculator;
    private ProductController productController;
    @BeforeEach
    public void setUp(){
        calculator=new Calculator();
    }

    @Test
    public void testAdd(){
        assertEquals(12, calculator.add(3, 9), "3 + 9 should equal 12");
        assertEquals(-3,calculator.add(-6,3),"-6 +3 should equal -3");
    }
    @Test
    public void testSubstract(){
        assertEquals(1,calculator.subStract(2,1),"2 -1 should equal to 1");
        assertEquals(-3,calculator.subStract(-2,1),"-2 -1 should equal to -3");
    }
    @Test
    public void testMultiply(){
        assertEquals(12,calculator.multiple(4,3),"4 *3 should equal to 12");
        assertEquals(24,calculator.multiple(-2,-12),"-2 -12 should equal to 24");
    }
    @Test
    public void testDivide(){
        assertEquals(4,calculator.divide(8,2),"8 /2 should equal to 4");
        assertEquals(1,calculator.divide(-11,-11),"-11/-11 should equal to 1");
        assertThrows(IllegalArgumentException.class,()->calculator.divide(1,0),"Division by zero should throw illegalArgumentException");
    }

}
