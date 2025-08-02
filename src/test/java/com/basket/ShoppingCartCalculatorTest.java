package com.basket;

import java.util.Arrays;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ShoppingCartCalculatorTest {
	ShoppingCartCalculator calc = new ShoppingCartCalculator();
	
	@Test
	public void testAppleSuccess() {
		Assert.assertEquals(calc.calcualteTotal(Arrays.asList("Apple")), 35);
	}

	@Test
	public void testMelonSuccess() {
		Assert.assertEquals(calc.calcualteTotal(Arrays.asList("Melon","Melon","Melon")), 100);
	}
	@Test
	public void testMelonFail() {
		int price=calc.calcualteTotal(Arrays.asList("Melon","Melon","Melon"));
		Assert.assertNotEquals(price, 50);
		
	}

	@Test
	public void testLimeSuccess() {
		Assert.assertEquals(calc.calcualteTotal(Arrays.asList("Lime","Lime","Lime")), 30);
	}
	

	@Test
	public void testMixedFruitSuccess() {
		Assert.assertEquals(calc.calcualteTotal(Arrays.asList("Apple","Apple","Banana","Melon","Melon","Lime","Lime","Lime","Lime")), 185);
	}
}
