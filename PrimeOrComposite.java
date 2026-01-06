import java.util.Scanner;
class PrimeOrComposite{
	public static boolean checkPrime(int digit){
		int count = 0;

		for(int i = 2; i < digit; i++){
			if(digit%i == 0){
				count++;
			}
		}

		if(count > 0){
			return false;
		}else{
			return true;
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int digit = sc.nextInt();

		if(checkPrime(digit) == true){
			System.out.println(digit+" is a Prime Number");
		}else{
			System.out.println(digit+" is a Composite Number");
		}
	}

}