package LogicalQuestionsOfArray;

public class FindLargest {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 50, 12, 90};
		
		int max = arr[0];
		
		for(int i = 1 ; i < arr.length ; i++) {
//			System.out.println(arr[i]);
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		
		System.out.println(max);
	}
}
