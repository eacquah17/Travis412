package travis_ci_tutorial_java;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import org.junit.Test;

public class SimpleCalculatorTest {
	@Test
	public void testAdd() {
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.add(1, 1), 2);
	}

	@Test
	public void testSubtractCases(){
		SimpleCalculator calc = new SimpleCalculator();
		
		assertEquals(calc.subtract(5,3), 2);

        assertEquals(calc.subtract(5, 5), 0);

        assertEquals(calc.subtract(5, 10), -5);

        assertEquals(calc.subtract(5, -3), 8);

        assertEquals(calc.subtract(7, 0), 7);
	}

	@Test
	public void testMultiply(){
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.multiply(2,2), 4);
	}

	@Test
	public void testDivide(){
		SimpleCalculator calc = new SimpleCalculator();
		assertEquals(calc.divide(6,3), 2);
	}

	@Test
	public void testDivideByZero(){

		SimpleCalculator calc = new SimpleCalculator();

		ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
		assertEquals("Cannot divide by zero", exception.getMessage());
	}

	@Test
	public void testDoubleDivideByZero(){

		SimpleCalculator calc = new SimpleCalculator();

		ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calc.divide(10.5, 0.0));
		assertEquals("Cannot divide by zero", exception.getMessage());
	}

	
}
