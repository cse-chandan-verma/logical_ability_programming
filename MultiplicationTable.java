import java.util.Scanner;

class MultiplicationTable{

	public static void forwardTable(int n, int m){
		for(int i = n; i <= m; i++){
			if(i%2 == 0){
				for(int j = 1; j <= 10; j++){
					System.out.println(i+" * "+j+" = "+ (i*j));
				}
				System.out.println();
			}
		}
	}

	public static void backwardTable(int n, int m){
		for(int i = n; i >= m; i--){
			if(i%2 != 0){
				for(int j = 10; j >= 1; j--){
					System.out.println(i+" * "+j+" = "+ (i*j));
				}
				System.out.println();
			}
		}
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number: ");
		int n = sc.nextInt();
		System.out.print("Enter second number: ");
		int m = sc.nextInt();

		if(n > m){
			backwardTable(n, m);
		}else{
			forwardTable(n, m);
		}
	}
}