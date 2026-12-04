package LogicalQuestionsOfString;

public class CountVovelConsonent {

	public static void main(String[] args) {
		
		String s = "Darshan";
		int vovel = 0, consonent = 0;
		
		s = s.toLowerCase();
		
		for(int i=0 ; i < s.length() ; i++ ) {
			char ch = s.charAt(i);
//			System.out.println(ch);
			
			if(ch=='a'|| ch == 'e' || ch == 'i'|| ch == 'o' || ch == 'u') {
				vovel = vovel + 1;
			}
			else {
				consonent ++;
			}
		}
		
		System.out.println("vovels = " + vovel);
		System.out.println("consonent = "+ consonent);
	}
}
