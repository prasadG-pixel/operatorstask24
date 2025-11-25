package _24_11_25;

public class Result {
	
	public static String passorfail(int marks) {
		
		if (marks > 35) {
			System.out.println("pass");
			
			if (marks > 75) {
				return "distinction";
			} else {
				return "pass";
			}
		} else {
			return "fail";
		}
	}
	
	public static void main(String[] args) {
		String results = passorfail(65);
		System.out.println(results);
	}
}
