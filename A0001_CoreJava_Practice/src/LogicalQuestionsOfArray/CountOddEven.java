package LogicalQuestionsOfArray;

public class CountOddEven {

	public static void main(String[] args) {
		int[] arr = {1,2,4,5,6,7,8};
		int odd = 0;
		int even = 0;
		
		for(int num : arr) {
			if(num % 2 == 0) {
				even = even + 1;
			}
			else {
				odd++;
			}
		}
		System.out.println("Even :" + even);
		System.out.println("Odd :" + odd);
	}
}
