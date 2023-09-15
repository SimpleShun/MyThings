import java.util.Scanner;

class What extends Throwable{
	static int len;
	public static void main(String[] args) {
		//finds the sum of numbers from 1 to 100
		//simple i know thanks
		//simple recursion 
		What w = new What();
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the number ");
		int val = w.sum(scan.nextInt());
		System.out.println(val);
		System.out.println(len);
	}

	int sum(int n){
		len++;
		return n!=1?n+sum(n-1):1;
	}
	/*int sum(int n){
		if ( n == 1){
			printStackTrace();
			return 1;
		}	
		else{
			return n + sum(n-1);
		}
		}*/
}