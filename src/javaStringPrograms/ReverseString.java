package javaStringPrograms;

import java.util.Scanner;

public class ReverseString {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String:");
		String originalString = scanner.nextLine();
		String[] words = originalString.trim().split("\\s+"); 
		StringBuilder reversedSentence = new StringBuilder();
		for(int i= words.length - 1; i >= 0; i--) {
			 reversedSentence.append(words[i]);
			if(i > 0) {
				reversedSentence.append(" ");
			}
		}
		System.out.println("originalString: \""+ originalString + "\"");
		System.out.println("Reversed Sentence:\""+ reversedSentence+ "\"");	
	}
}