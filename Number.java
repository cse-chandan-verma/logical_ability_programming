import java.util.Scanner;
class Number{
	public static void isDeficientPerfectAbundant(int n){
		if(n > 0){
			int sum = 0;
			for(int i = 1; i < n; i++){
				if(n % i == 0){
					sum += i;
				}
			}

			if(sum < n){
				System.out.println(n+" is a Deficient Number");
			}
			if(sum > n){
				System.out.println(n+" is a Abundant Number");
			}
			if(sum < n){
				System.out.println(n+" is a Perfect Number");
			}
		}else{
			System.out.println("Invalid Number");
		}

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a digit: ");
		int n = sc.nextInt();
		isDeficientPerfectAbundant(n);
	}
}