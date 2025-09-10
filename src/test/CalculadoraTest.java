package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import calculadora.Calculadora;
import calculadora.illegalArgumentException;

class CalculadoraTest {
	
	Calculadora calc = new Calculadora();

	@Test
	void testSubtração() {
		assertEquals(1.0, calc.subtração(3.0, 2.0));
	}
	
	@Test
	void testMultiplicação() {
		assertEquals(6.0, calc.multiplicação(2.0, 3.0));
	}
	
	@Test
	void testDivisão() throws illegalArgumentException {
		assertEquals(2.0, calc.divisão(6.0, 3.0));
	}
	
	@Test
	void testPotenciação() {
		assertEquals(8.0, calc.potenciação(2.0, 3.0));
	}
}