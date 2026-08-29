package day5;

public class palindrome {
	public static void main(String[] args) {
		String text="madam";
		String reverse=" ";
		for(int i=text.length()-1;i>=0;i--) {
			 reverse = reverse + text.charAt(i);
		}
		if(text.equals(reverse)) {
			System.out.println("is  not palindrome");
		}
		else {
			System.out.println("is palindrome");
		}
	}

}
