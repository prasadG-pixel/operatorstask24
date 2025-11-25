package _24_11_25;

public class temperature {
	
	public static String weather(int celsius) {
		if(celsius<=0) {
			return "cold";
		}
		if(celsius>0 && celsius<20) {
			return "warm";
		}
		else {
			return "hot";
		}
		
	}
	public static void main(String[] args) {
		String result=weather(20);
		System.out.println(result);
	}
}
