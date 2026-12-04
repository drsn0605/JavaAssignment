package LogicalQuestionsOfArray;

public class SearchElementinArray {
	public static void main(String[] args) {
		
		int[] arr = {10,20,45,67,90,14,21};
		int search = 20;
		boolean found = false;
		
		for(int num : arr) {
			if(num == search) {
				found = true;
				break;
			}
		}
		System.out.println(found ? "Found" : "Not found");
	}
}
