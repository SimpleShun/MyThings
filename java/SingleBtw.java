//jst kidding it's an implementation of singly linked list
//it allows yuuu to add a node at any position or not, your choice
//also prints the entire linked list because why not
//and no i didn't lie on the file name
//also the code is shitty because ofcourse it is
import java.util.Scanner;

public class SingleBtw{
	private int length = 0;
	private Node head;
	private Node tail;
	private Scanner sc = new Scanner(System.in);
	static class Node{
		int nodevalue;
		int position = 0;
		Node next;
		Node(int value){
			nodevalue = value;
		}
	}
	public static void main(String[] args){
		SingleBtw single = new SingleBtw();
		single.start(single);
	}
	void start(SingleBtw s){
		printlist();
		System.out.println("the current list length="+length);
		System.out.println("Enter your opertaion");
		System.out.println("1 for adding, 2 for deleting and 3 for searching");
		switch(sc.nextInt()){
		case 1:
			add(s);
			start(s);
			break;
		case 2:
			break;
		case 3:
			break;
		default:

		}
	}
	void printlist(){
		Node pl = head;
		for(int j = 0 ; j<length ;j++){
			System.out.println("curr position "+pl.position+" value is "+pl.nodevalue);
			pl = pl.next;
		}
	}
	void updatePosition(Node no){
		do{
			no.position++;	
			if(no.next!=null)
				no = no.next;
		}while(no.next != null);
	}
	void add(SingleBtw s){
		System.out.println("enter a value");
		SingleBtw.Node n = new SingleBtw.Node(sc.nextInt());
		//here comes our lord and saviour if-else statements, truly the work of a devil or creation of god , you decide.~
		if( head == null && tail == null){
			head = tail = n;
		}
		else{			
			System.out.println("k fine,want to specify a position???(y/n)");	
			char c = sc.next().charAt(0);	
			if(c == 'y' || c == 'Y' ){
				boolean bool = true;// if i need a variable i need it on the spot!!!!!!
				int tempPos = 0;
				while(bool){//oh what yuuu wanted to enter invalid position good luck doing that !!
					System.out.println("Enter the position");
					System.out.println("no negative plz, it doesnt break my code promise :)");
					tempPos = sc.nextInt();
					if(tempPos < 0){
						System.out.println("HA!!!! you thot~");
					}
					if(tempPos < length && tempPos>=0){
						bool = false;
					}
					else
						System.out.println("check the length bro!!!(position is length-1 btw )");						
				}

				if(tempPos == 0){
					n.next = head;
					head = n;
					head.position = tempPos;
					//needs a location updater, nvm did it !! 
					updatePosition(head.next);
				}
				else{

					Node tempNode = head;
					while(!(tempPos-1 == tempNode.position)){
						tempNode = tempNode.next;
					}
					n.next = tempNode.next;
					n.position = tempPos;
					tempNode.next = n;
					updatePosition(n.next);
				}
			}
			else{
				tail.next = n;
				tail = n;
				tail.position = length;
			}
		}
		length++;//book keeping lads!!	
		
	}
}