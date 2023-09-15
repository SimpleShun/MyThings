import java.util.Scanner;

public class Stackarray{
	int[] stack = new int[10];
	Scanner sc = new Scanner(System.in);
	int top;
	int length = -1;
	public static void main(String[] args) {
		Stackarray s = new Stackarray();	
		s.start();
	}
	void start(){
		System.out.println("what do you want to perform");
		System.out.println("1 for push, 2 for pop and 3 for peek");
		switch(sc.nextInt()){
		case 1:
			push();
			System.out.println(length);
			start();
			break;
		case 2:
			pop();
			System.out.println(length);
			start();
			break;
		case 3:
			peek();
			System.out.println(length);
			start();
			break;
		default:
			System.out.println("69");
		}
	}
	void push(){
		if(length == stack.length){
			System.out.println("stack overflow");
		}
		else{
			length++;
			System.out.println("ENTER THE NUMBER");
			stack[length] = sc.nextInt();
			top = stack[length];
		}
	}
	void pop(){
		if(length == -1){
			System.out.println("cant lmao");
		}
		else{
			length--;
			System.out.println("this has been removed "+top);
			top = length==-1?0:stack[length];
		}
	}
	void peek(){
		System.out.println(top);
	}

}