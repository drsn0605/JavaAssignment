package OOPS_04;

abstract class Bank {
	final void calculateInterest() {
		System.out.println("Calculating interest using bank rules");
	}
}

class SBI extends Bank{
	public static void main(String[] args) {
		SBI s1 = new SBI();
		s1.calculateInterest();
	}
}


