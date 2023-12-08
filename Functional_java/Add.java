import java.util.Scanner;

public class Add{
	public static void main(String[] args) {
		new Add();
	}
	Add(){
		System.out.println("sum is " + add.apply(2).apply(3));
	}	
	function<Integer,function<Integer,Integer>> add = x -> y -> x+y;	
	/*function<Integer,function<Integer,Integer>> add = new function<>(){
		public function<Integer,Integer> apply(Integer x){
			return  new function<Integer,Integer>() {
				public Integer apply(Integer y){
					return x+y;
				}
			};
		}
	};*/
}
interface function<u,t>{
	public t apply(u arg);
}
