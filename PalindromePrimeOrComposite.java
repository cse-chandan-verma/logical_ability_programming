import java.util.Scanner;

class PalindromePrimeOrComposite{
	public static boolean CheckPalindrome(int num){
		int temp_num = num;
		int reverse = 0;

		while(temp_num != 0){
			int temp = temp_num%10;
			reverse = (reverse*10) + temp;
			temp_num /= 10;
		}

		if(reverse == num){
			return true;
		}
		return false;
	}

	public static boolean checkPrime(int digit){
		int count = 0;

		for(int i = 2; i < digit; i++){
			if(digit%i == 0){
				count++;
			}
		}

		if(count == 0){
			return true;
		}

		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = sc.nextInt();


		if(CheckPalindrome(num) && checkPrime(num)){
			System.out.println(num+" is Palindrome Prime Number");
		}else{
			System.out.println(num+" is a Palindrome Composite Number");
		}
	}
}