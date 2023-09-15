import java.util.Scanner;

public class Que{
	Node headNode;
	Node tailNode;
	int length;
	static class Node{
		int nodeValue;
		Node nextNode;
		Node(int val){
			this.nodeValue = val;
		}
		Node(){}
	}
	public static void main(String[] args){
		Que q = new Que();
		q.doIt(q);

	}
	void doIt(Que q){
		System.out.println("what you want to do?");
		System.out.println("1 for append,2 for del , 3 for peek");
		switch(new Scanner(System.in).nextInt()){
		case 1:
			System.out.println("Enter the value to add");
			q.addNode(new Scanner(System.in).nextInt());
			q.doIt(q);
			break;
		case 2:
			q.removeNode(q);
			q.doIt(q);
			break;
		case 3:
			q.peek(q);
			q.doIt(q);
			break;
		default:
			System.out.println("bye lmao");
		}
	}
	/*Que(){
		headNode = new Que.Node();
		tailNode = new Que.Node();
		length = 0;
	}*/
	void peek(Que q){
		if(q.length == 0 ){
			System.out.println("There is nothing bozo, go away");
		}
		else{
			System.out.println("the head value is "+headNode.nodeValue);
		}
	}
	void addNode(int value){
		length++;
		Que.Node n = new Que.Node(value);
		if(this.length == 1){
			headNode = tailNode = n;
		}
		else{
			tailNode.nextNode = n;
			tailNode = n;
		}
	}
	void removeNode(Que q){
		if(q.length == 0 ){
			System.out.println("can't lmao");
		}
		else{
			System.out.println("value was "+headNode.nodeValue+" and it is now removed");
			Que.Node temp = headNode;
			headNode = headNode.nextNode;
			temp.nextNode = null;
			q.length--;
			System.out.println(q.length);
		}
	}
}