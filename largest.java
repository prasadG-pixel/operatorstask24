package _24_11_25;

public class largest {
	
	public static String large(int a,int b,int c) {
		
		if(a>b) {
			if(a>c) {
				return +a + "is large";
			}
		}
		else if(b>c) {
			return +b + "is large";
		}
		return +c + " is large";
	}
	
	public static void main(String[] args) {
		
		
		String result=large(20,10,30);
		
		System.out.println(result);
	}
}
