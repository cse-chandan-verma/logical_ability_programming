class SpyNumber{
	public static void main(String[] args) {
		int num = 4121;
		int digit_sum = 0;
		int digit_product = 1;
		int temp = num;

		while(temp != 0){
			digit_sum += temp%10;
			digit_product *= temp%10;
			temp /= 10;
		}

		if(digit_sum == digit_product){
			System.out.println(num +" is a Spy Number");
		}else{
			System.out.println(num + " is not a Spy Number");
		}
	}
}