package _24_11_25;

public class vowels {
	
	public static int vowel(char ch) {
		if(ch=='A' || ch=='a' || ch=='E' || ch=='e' || ch=='I' || ch=='i' || ch=='O' || ch=='o' || ch=='U' || ch=='u') {
			return 1;
		}
		return 0;
	}
	
	public static void main(String[] args) {
		
		
		char ch='a';
		
		int result=vowel(ch);
		
		if(result==1) {
			System.out.println(ch + "is vowel");
		}
		else {
		System.out.println(ch + "is not a vowel");
	}
		}
}
