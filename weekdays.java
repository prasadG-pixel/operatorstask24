package _24_11_25;

public class weekdays {

	static int number;
	
	public static String days(int number) {
		
		switch(number) {
		case 1:
			return "Monday";
			
		case 2:
			return "Tuesday";
			
		case 3:
			return "Wednesday";
			
		case 4:
			return "Thursday";
			
		case 5:
			return "Friday";
			
		case 6:
			return "Saturday";
			
		case 7:
			return "Sunday";
			
		default:
			return "enter correct number";
		}
				
	}
	
	public static void main(String[] args) {
		
		String result=days(1);
		System.out.println(result);
	}
}
