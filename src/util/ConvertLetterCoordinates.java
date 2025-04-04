package util;

import java.util.Arrays;
import java.util.List;

public class ConvertLetterCoordinates {

	public static List<Integer> toIntegers(char x, char y) {
		List<Integer> liste = Arrays.asList((int) x,(int) y);
		for(int i = 0; i < 2; i++) {
			if(liste.get(i)>=65 && liste.get(i)<=90) {
				liste.set(i,liste.get(i) - 65);
			}
			if(liste.get(i)>=97 && liste.get(i)<=122) {
				liste.set(i,liste.get(i) - 97 + 26);
			}
		}
		return liste;
	}
	
	public static List<Integer> toLetters(int x, int y) {
		List<Integer> liste = Arrays.asList((int) x,(int) y);
		for(int i = 0; i < 2; i++) {
			if(liste.get(i)>=65 && liste.get(i)<=90) {
				liste.set(i,liste.get(i) - 65);
			}
			if(liste.get(i)>=97 && liste.get(i)<=122) {
				liste.set(i,liste.get(i) - 97 + 26);
			}
		}
		return liste;
	}

}
