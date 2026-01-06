class SuperNumber{
	public static void main(String[] args) {
		int num = 3342;
		int Even_digit_sum = 0;
		int Odd_digit_sum = 0;
		int temp = num;

		while(temp != 0){
			int n = temp%10;
			if(n%2 == 0){
				Even_digit_sum += n;
			}else {
				Odd_digit_sum += n;
			}

			temp /= 10;

		}

		if(Even_digit_sum == Odd_digit_sum){
			System.out.println(num +" is Super Number");
		}else{
			System.out.println(num +" is not Super Number");
		}
	}
}