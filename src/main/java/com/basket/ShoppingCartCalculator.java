package com.basket;

import java.util.List;

public class ShoppingCartCalculator {

	public int calcualteTotal(List<String> items) {
		int total = 0;
		int melonCount = 0;
		int limeCount = 0;

		for (String item : items) {
			if (item == null)
				continue;
			switch (item.trim().toLowerCase()) {
			case "apple":
				total += 35;
				break;
			case "banana":
				total += 20;
				break;
			case "melon":
				melonCount++;
				if (melonCount % 2 != 0)
					total += 50;
				break;
			case "lime":
				limeCount++;
				if (limeCount % 3 != 0)
					total += 15;
				break;
			default:
				break;
			}
		}
		return total;
	}
}
