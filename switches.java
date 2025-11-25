package _24_11_25;

import java.util.Scanner;

public class switches {
	
	
	public static int calculator(int num1,int num2,String operator) {
		
		
		
		switch(operator) {
		
		case "+":
			return num1+num2;
			
		case "-" :
			 return num1-num2;
			
			
		case "*":
			return num1*num2;
			
			
		case "/" :
			return num1/num2;
		
			
		default:
			System.out.println("entered wrong number");
		
		return 0;
			
				
		}
		
	}
	
	
	
	   public static void main(String[] args) {
		   Scanner s=new Scanner(System.in);
		   System.out.println("etner operators: + - * /");
		   String op=s.nextLine();
		   s.close();
		   
		   int result=calculator(10,20,op);
		   System.out.println(result);
		   
		   
	}
}
