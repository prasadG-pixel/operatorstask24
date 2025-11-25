package _24_11_25;

public class postiveornegitive {
	
	public static String numberchecking(int num) {
		if(num>0) {
			return "positive";
		}
		else if(num<0) {
			return "Negitive";
		}
	return null;	
	}

	public static void main(String[] args) {
		int num=0;
		
		
		System.out.println(numberchecking(num));
	}
}
