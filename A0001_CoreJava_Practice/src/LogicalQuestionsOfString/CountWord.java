package LogicalQuestionsOfString;

import java.util.Arrays;

public class CountWord {

	public static void main(String[] args) {
		String s = "i love Java";
		
		String[] words = s.split(" ");
		System.out.println(words.length);
		
		System.out.println("--------------------------------");
		
		//here we can user toString method to get all words seperately.
		System.out.println(Arrays.toString(words));  //this how we get all words seperately.
		
		System.out.println("--------------------------------");
		
		//if we want all words in next line - 
		for(String word : words) {
			System.out.println(word);
		}
	}
}
