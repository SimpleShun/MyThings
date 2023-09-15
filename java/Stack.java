import java.util.Scanner;

public class Stack{
	Node top;
	int length = -1;
	class Node{
		Node prevNode;
		int nodeValue;
		Node(int val){
			this.nodeValue = val;
		}
	}
	public static void main(String[] args){
		Stack s = new Stack();
		s.start(s);	
	}
	void start(Stack s){
		System.out.println("Enter the operation");
		System.out.println("1 for push, 2 for pop and 3 for peek");
		switch(new Scanner(System.in).nextInt()){
		case 1:
			System.out.println("enter the value");
			s.push(s,new Scanner(System.in).nextInt());
			s.start(s);
			break;
		case 2:
			s.pop(s);
			s.start(s);
			break;
		case 3:
			int v = s.peek(s);
			if(v!=0){
				System.out.println("--peeked at the top value was: "+v);
			}
			else{
				System.out.println("there aint no value dawg");
			}
			s.start(s);
		default:
			System.out.println("what da fuk????");
		}
	}
	void pop(Stack s){
		if(s.top == null){
			System.out.println("cant lmao");
		}
		else{
			System.out.println("--the value "+s.top.nodeValue+" had been removed, rip value that was removed");	
			s.top = s.top.prevNode;
			s.length--;
		}
	}
	void push(Stack s, int number){
		s.length++;
		Node n = new Node(number);
		n.prevNode = s.top;
		s.top = n;
	}
	int peek(Stack s){
		return s.top!=null?s.top.nodeValue:0;
	}

}