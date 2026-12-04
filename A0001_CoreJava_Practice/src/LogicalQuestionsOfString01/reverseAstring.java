package LogicalQuestionsOfString01;

public class reverseAstring {

	public static void main(String[] args) {
//		String str = "Darshan Patel";
//		for (int i = str.length() - 1; i >= 0; i--) {
//			System.out.println(str.charAt(i));
//		}
		
		//reverse words and reverse each word's character
		String str = "He is very cheerfull guy";
		String[] words = str.split(" ");
		for(int i = words.length-1; i>=0; i-- ) {
//			System.out.print(words[i]+" ");
			for(int j = words[i].length()-1; j>=0; j--) {
				System.out.print(words[i].charAt(j));
			}
			
			System.out.print(" ");
		}
		
	}

}
