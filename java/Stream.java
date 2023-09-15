import java.io.FileInputStream;

public class Stream{
	private FileInputStream fin ;
	private int i;
	public static void main(String []args){
		new Stream();
	}
	Stream(){
		try{
			 fin = new FileInputStream("try.txt");
			 do{
			 	i = fin.read();
			 System.out.print((char)i);
			 }while(i!= -1);
			 fin.close();
		}catch(Exception e){
			System.out.println("what da fuk you doing??");
		}
	}
}