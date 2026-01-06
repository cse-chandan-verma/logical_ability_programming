class AutobiographicNumber{
	public static void main(String[] args) {
		int num = 1221;
		int count = 0;
		int digit_sum = 0;
		int temp = num;

		while(temp != 0){
			digit_sum += temp%10;
			count++;
			temp /= 10;
		}

		if(digit_sum == count){
			System.out.println(num + " is an Autobiographic Number");
		}else{
			System.out.println(num + " is not an Autobiographic Number");
		}
	}
}

// git init
// git add README.md
// git commit -m "first commit"
// git branch -M main
// git remote add origin https://github.com/cse-chandan-verma/logical_ability_programming.git
// git push -u origin main