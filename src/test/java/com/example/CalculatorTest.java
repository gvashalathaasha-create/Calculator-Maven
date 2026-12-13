package com.example;
import org.junit.Test;
import static org.junit.Assert.*;
public class CalculatorTest {
  @Test public void testAdd(){ assertEquals(5, new Calculator().add(2,3)); }
  @Test public void testSub(){ assertEquals(1, new Calculator().sub(3,2)); }
  @Test public void testMul(){ assertEquals(6, new Calculator().mul(2,3)); }
}
