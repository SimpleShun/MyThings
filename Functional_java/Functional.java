import java.util.Scanner;

public class Functional{
	public static void main(String[] args) {
			new Functional().actualMain();
	}
	public void actualMain(){
		System.out.println("Entnr a number");
		System.out.println("this number will have its value squared then tripled");
		Integer n = new Scanner(System.in).nextInt();
		System.out.println(compose(triple,square).apply(n));
	}

	Function<Integer, Integer> triple = arg -> arg*3;
	/*Function<Integer,Integer> triple = new Function<>(){
		@Override
		public Integer apply (Integer arg){
			return arg*3;
		}
	};*/

	Function<Integer,Integer> square = sq->sq*sq;
	/*Function<Integer,Integer> square = new Function<>(){
		@Override
			public Integer apply(Integer arg){
				return arg*arg;
			}
	};*/

	/*Function<Integer,Integer> compose(final Function<Integer,Integer> f1,final Function<Integer,Integer> f2){
		return new Function<Integer,Integer>(){
			public Integer apply(Integer arg){
				return f1.apply(f2.apply(arg));
			}
		};
	}*/
	static Function<Integer,Integer> compose(Function<Integer,Integer> f1, Function<Integer,Integer> f2){
		return arg -> f1.apply(f2.apply(arg));
	}
}

interface Function <t,u>{
	u apply (t arg);
}
////////////////////////////////////