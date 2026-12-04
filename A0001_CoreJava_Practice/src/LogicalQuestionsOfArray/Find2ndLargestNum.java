package LogicalQuestionsOfArray;

public class Find2ndLargestNum {

	public static void main(String[] args) {
		int arr[] = {12,34,65,87,108,506};
		
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE; 
		
		for(int num : arr) {
			if(num > largest) {
				secondLargest = largest;
				largest = num;
			}
			else if (num > secondLargest && num != largest) {
				secondLargest = num;
			}
		}
		
		System.out.println("2nd largest :" + secondLargest);
	}
}
