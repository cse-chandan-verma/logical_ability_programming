class BeautifulNumber{
	public static void main(String[] args) {
		int num = 1234;
		int Odd_digit_count = 0;
		int Even_digit_count = 0;
		int temp = num;

		while(temp != 0){
			int n = temp%10;
			if(n%2 == 0){
				Even_digit_count++;
			}else if(n%2 != 0){
				Odd_digit_count++;
			}

			temp /= 10;
		}

		if(Odd_digit_count == Even_digit_count){
			System.out.println(num +" is Beautiful Number");
		}else{
			System.out.println(num +" is not Beautiful Number");
		}

	}
}