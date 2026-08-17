package naveen;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class occurance2 {
	public static void main(String[] args) {
		String str = "i love programming";
		Map<Character, Integer> map = new LinkedHashMap<>();
		for (char ch : str.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}
		for (Entry<Character, Integer> entry : map.entrySet()) {
			if (entry.getValue() == 1) {
				System.out.println("first non repeated character: " + entry.getKey());
				break;
			}
		}
	}
}