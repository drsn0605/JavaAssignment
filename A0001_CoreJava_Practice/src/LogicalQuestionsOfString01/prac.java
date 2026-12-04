package LogicalQuestionsOfString01;

public class prac {

	public static void main(String[] args) {
		String str = "madam wished good luck to naman.";
		str = str.replaceAll("[^a-zA-Z ]", "");
		String[] words = str.split(" ");
		int count = 0;
		
		for(int i = 0; i <= words.length-1 ; i++) {
//			System.out.println(words[i]+" ");
			String rev = "";
			for(int j = words[i].length()-1; j>=0; j--) {
				rev = rev + words[i].charAt(j);
			}
			if(rev.equals(words[i])) {
				count++;
			}
		
		}
		System.out.println(count);
	}
}
