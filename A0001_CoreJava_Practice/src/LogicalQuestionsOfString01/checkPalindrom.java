package LogicalQuestionsOfString01;

public class checkPalindrom {

	public static void main(String[] args) {
		
		//count how many words are palindrome in this sentence.
		String str = "naman is submiting the assignment to madam madam.";
		 
		str = str.replaceAll("[^a-zA-Z ]", "");     
		//[^a-zA-Z ] -> Remove all punctuation, numbers, and special characters from the sentence,
		//while keeping letters and spaces.
		System.out.println(str);        //output = str = "naman is submiting the assignment to madam madam"   -> removed .
		
		int count = 0;
		String[] words = str.split(" ");
		for(int i = words.length-1; i>=0; i--) {
			
			String rev = "";
//			System.out.print(words[i]+" ");
			for(int j = words[i].length()-1; j>=0; j--) {
				rev = rev + words[i].charAt(j);
			}
			if(rev.equals(words[i])) {
				count++;
			}
		}
		System.out.println(count);
		
		
		
		
//		String rev = "";
//		for(int i = str.length()-1; i>=0; i--) {
////			System.out.print(str.charAt(i));
//			rev = rev + str.charAt(i);
//		}
////		System.out.println(rev);
//		if(rev.equals(str)) {
//			System.out.println("palindrome");
//		}else {
//			System.out.println("not palindrome");
//		}
	}
}
