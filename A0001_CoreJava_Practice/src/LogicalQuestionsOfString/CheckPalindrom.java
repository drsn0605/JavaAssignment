package LogicalQuestionsOfString;

public class CheckPalindrom {
	public static void main(String[] args) {
		
		String s = "madam";
		String rev = "";
		
		for(int i = s.length()-1; i>=0; i--) {
//			System.out.print(s.charAt(i));
			rev = rev + s.charAt(i);
		}
		
//		System.out.println(rev);
		
		if(s.equals(rev)) {
			System.out.println("Palindrom");
		}
		else {
			System.out.println("Not palindrom");
		}
		
	}
}
