package javaStringPrograms;
import java.util.Scanner;
public class RemoveCharacter {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a String:");
		String originalString = scanner.nextLine();
		if(originalString.length() > 1) {
			String newString = originalString.substring(1,originalString.length() - 1);
			System.out.println("originalString:" + originalString);
			System.out.println("Modified Srtring:" + newString);
		}else {
			System.out.println("String is Too short to remove characters.");
		}
	}
}