package LogicalQuestionsOfArray;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr = {1,3,5,2,78,24,90};
		
		for(int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i] + " ");
		}
	}
}
