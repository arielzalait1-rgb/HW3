package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
	
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> values = entry.getValue();
				
				if (!counts.containsKey(key)) {
					counts.put(key, new HashMap<>());
				}
				Map<String, Integer> stringCounts = counts.get(key);
				for (String value : values) {
					int currentCount = stringCounts.getOrDefault(value, 0);
					stringCounts.put(value, currentCount + 1);
				}
			}
		}
	
		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> stringCounts = entry.getValue();
			int maxCount = 0;
			for (int count : stringCounts.values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(key, maxCount);
		}
		return result;
	}
	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				int modA = a % p;
				int modB = b % p;
				if (modA == modB) {
					return 0;
				}
				return Double.compare(Math.cos(modA), Math.cos(modB));
			}
		};
		Collections.sort(result, comparator);
		return result;
	}
}
