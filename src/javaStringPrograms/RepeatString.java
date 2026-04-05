package javaStringPrograms;

import java.util.Scanner;

public class RepeatString {
	public static void main(String[] args) {
		           Scanner scanner = new Scanner(System.in);
		            String n, a[];
		            int i,j,l;
		            System.out.println("Enter the string: ");
		            n = scanner.nextLine();
		            a=n.split("");
		            l = a.length;
		            System.out.println("Repeated characters in string are:");
		            for(i=0; i<l; i++){
		                for(j=i+1; j<l; j++){
		                    if(a[i].equals(a[j])) {
		                        System.out.println(a[i]);
		                    }
		                }
		            }
		      }
		}