package LogicalQuestionsOfString;

public class CountOccurance {

	public static void main(String[] args) {
		
		String s = "good morning";
		char search = 'o';
		
		int count = 0;
		
		for(int i = 0; i < s.length(); i++) {
//			System.out.println(s.charAt(i));
			
			if(s.charAt(i)== search) {
				count++;
			}
		}
		System.out.println(count);
	}
}
