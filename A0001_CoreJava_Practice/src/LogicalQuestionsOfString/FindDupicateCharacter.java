package LogicalQuestionsOfString;

public class FindDupicateCharacter {

	public static void main(String[] args) {
		
//		String str = "programming";
//		for(int i=0; i<str.length(); i++) {
//			for(int j = i+1 ; j<str.length(); j++) {
//				if(str.charAt(i) == str.charAt(j)) {
//					System.out.println(str.charAt(i));
//					break;
//				}
//			}
//		}
		
		String str = "Darshan patel, i am living in Navsari district";
		str = str.replace(" ", "").toLowerCase();
		for(int i = 0; i <str.length();i++) {
			
			//skip if already printed.
			boolean alreadyPrinted = false;
			for(int k = 0; k<i;k++) {
				if(str.charAt(i)==str.charAt(k)) {
					alreadyPrinted = true;
				}
			}
			
			if(alreadyPrinted) 
				continue;
			
			for(int j = i+1;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					System.out.println(str.charAt(i));
					break;
				}
			}
		}
	}
}
