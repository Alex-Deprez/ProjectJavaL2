package util;

import java.util.ArrayList;
import java.util.List;

public class ConvertCoordinates {

	public static List<Integer> toIntegers(char x, char y) {
		List<Integer> result = new ArrayList<>();
        for (char c : new char[] {x, y}) {
            if (c >= 'A' && c <= 'Z') {
                result.add(c - 'A');
            } else if (c >= 'a' && c <= 'z') {
                result.add(c - 'a' + 26);
            } else {
                throw new IllegalArgumentException("Character must be A-Z or a-z");
            }
        }
        return result;
	}

	public static List<String> toLetters(int x, int y) {
		List<String> result = new ArrayList<>();
        for (int i : new int[] {x, y}) {
            if (i >= 0 && i < 26) {
                result.add(Character.toString((char) ('A' + i)));
            } else if (i >= 26 && i < 52) {
                result.add(Character.toString((char) ('A' + i)));
            } else {
                throw new IllegalArgumentException("Index must be in range 0–51");
            }
        }
        return result;
	}

}