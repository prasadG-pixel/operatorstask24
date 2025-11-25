package _24_11_25;

public class voting {
	
	public String eligible(int age) {
		if(age>=18) {
			return "eligible for voting";
		}
		
		else {
			return "not eligible for voting";
		}
		
	}
	public static void main(String[] args) {
		System.out.println(new voting().eligible(18));
	}
}
