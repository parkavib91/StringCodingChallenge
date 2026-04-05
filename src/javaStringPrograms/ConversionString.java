package javaStringPrograms;

import java.util.Scanner;

public class ConversionString {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String:");
		String originalStr = scanner.nextLine();
		String upperCaseStr = "";
		String lowerCaseStr = "";
		
	    for(int i = 0;i < originalStr.length(); i++) {
	    	char c = originalStr.charAt(i);
	    	if(c >= 'a' && c <= 'z') {
		    	c = (char) (c - 32);
		    }
			upperCaseStr += c;
	    }
		for(int i = 0; i < originalStr.length();i++) {
			char c = originalStr.charAt(i);
			if(c >='A' && c<='Z') {
				c = (char) (c + 32);
			}
			lowerCaseStr += c;
		}
		System.out.println("Original String: " + originalStr);
	    System.out.println("Uppercase String: " + upperCaseStr);
	    System.out.println("Lowercase String: " + lowerCaseStr);
}
}
