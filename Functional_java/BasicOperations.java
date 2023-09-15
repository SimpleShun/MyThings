public class BasicOperations{
	public static void main(String[] args) {
		new BasicOperations();
	}

	BasicOperations(){
		//compose add and subtract function;
		function<Integer,Integer> F = compose.apply(square).apply(cube);
		
		System.out.println(F.apply(3));
		System.out.println(add.apply(4).apply(5));
		System.out.println(subtract.apply(10).apply(3));
		System.out.println(multiply.apply(3).apply(10));
	}
	function<function<function<Integer,Integer>,function<Integer,Integer>>,function<Integer,Integer>> compose = f1->f2->f3->f1.apply(f2.apply(f3));

	function<Integer,Integer> square = x-> x*x;
	function<Integer,Integer> cube = x-> x*x*x;

	function<function<Integer,Integer>,Integer> add = x-> y-> x+y;
	function<function<Integer,Integer>,Integer> subtract = x-> y->x-y;
	function<function<Integer,Integer>,Integer> multiply = x-> y-> x*y;
	//where is divsion, no idea lmao!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
	//jk because p/q is undefined if q == 0 causing a sideeffect ?? according to functional programming paradigm...and havent studied that far yet
}
interface function<deez,nuts>{
	public deez apply(nuts arg);
}