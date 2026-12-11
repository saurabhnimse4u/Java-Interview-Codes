package Code1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class capgeminiInterviewCode {

	public static void main(String[] args) {

		String[] product_Names = { "Milk", "Bread", "Eggs", "Milk", "Cheese" };

		Map<String, Integer> map = new HashMap<>();

		for (String product : product_Names) {
			map.put(product, map.getOrDefault(product, 0) + 1);
		}

		List<String> result = new ArrayList<>();
		// Add duplicates

		for (String product : product_Names) {
			if (map.get(product) > 1) {
				result.add(product);
			}
		}

		// Non Duplicates

		for (String product : product_Names) {
			if (map.get(product) == 1) {
				result.add(product);
			}
		}

		System.out.println(result);
	}
}
