package _24_11_25;



public class leapyear {
	
	

	
	public static String leap(int year) {
		
		if((year%400==0) || (year%4==0 && year%100 !=0)){
			return "leapyear";
		}
		else {
			return "not a leap year";
		}
		
	}
	
	public static void main(String[] args) {
		
		String result=leap(1900);
		System.out.println(result);
		
	
	}
}
