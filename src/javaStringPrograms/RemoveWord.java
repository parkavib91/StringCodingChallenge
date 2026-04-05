package javaStringPrograms;
import java.util.Scanner;
public class RemoveWord {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String:");
		String originalString = scanner.nextLine();
		System.out.println("input a Word to remove:");
		String Word = scanner.nextLine();
		String replacement = "";
		String NewString = originalString.replace(Word,replacement);
		System.out.println("originalString:" + originalString);
		System.out.println("New String:" + NewString);
	}
}