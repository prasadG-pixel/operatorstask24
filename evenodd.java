package _24_11_25;

import java.util.Scanner;

public class evenodd {
	 
	public static String evenorodd(int num) {
		if(num%2==0) {
			return "even";
		}
		else
		{
			return "odd";
		}
		
	}
	
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter your number");
		int num=s.nextInt();
		s.close();
		
		System.out.println(evenorodd(num));
		
		
	}
}
