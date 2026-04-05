package javaStringPrograms;
import java.util.Scanner;
public class Vowels {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string:");
		String input = sc.nextLine();
		String inputlow = input.toLowerCase();
		int vowel = 0;
		for(int i = 0;i<inputlow.length();i++) {
			char ch= inputlow.charAt(i);
			if((ch =='a'||ch=='e'||ch=='i'||ch =='o'||ch =='u')) {			
				vowel++;
				continue;
			}
		}
		System.out.println("Number of Vowels in a given String are:"+vowel);
	}
}