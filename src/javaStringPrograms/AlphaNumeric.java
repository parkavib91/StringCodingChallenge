package javaStringPrograms;

public class AlphaNumeric {
	public static void main(String[] args) {
		String inputString = "ge75#41da";
		String digitsOnly = inputString.replaceAll("[^\\d]","");
		System.out.println("original string:"+ inputString);
		System.out.println("Extracted Digits:"+ digitsOnly);
	}
}
