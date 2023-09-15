public class Compose{
	public static void main(String[] args) {
		new Compose();
	}
	Compose(){
		System.out.println(f.apply(2));
	}

	function<Integer,Integer> square = arg -> arg*arg;
	function<Integer,Integer> triple = arg -> arg*3;

	function<function<Integer,Integer>,
			function<function<Integer,Integer>,function<Integer,Integer>>> compose = x-> y->z-> x.apply(y.apply(z));

	function<Integer,Integer> f = compose.apply(square).apply(triple);
}
interface function<u,t>{
	public t apply(u arg);
}