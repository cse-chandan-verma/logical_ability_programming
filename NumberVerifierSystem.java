class NumberVerifierSystem{
	public static void main(String[] args) {
		
		int n = -12;

		if((n < 0 ) && (n % 2 == 0)){
			System.out.println(n+" is a Negative and Even Number");
		} 
		else if((n < 0 ) && (n % 2 != 0)){
			System.out.println(n+" is a Negative and Odd Number");
		}
		else if((n > 0 ) && (n % 2 == 0)){
			System.out.println(n+" is a Positive and Even Number");
		}
		else if((n > 0 ) && (n % 2 != 0)){
			System.out.println(n+" is a Positive and Odd Number");
		}
		else if((n == 0 ) && (n % 2 == 0) && (n / 2 == 0)){
			System.out.println(n+" is a Neutral Number");
		}
		else{
			System.out.println("Invalid input!!!");
		}

	}
}