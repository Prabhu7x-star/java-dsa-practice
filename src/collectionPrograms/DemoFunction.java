package collectionPrograms;

import java.util.function.BiFunction;
import java.util.function.Function;

public class DemoFunction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Function<Integer,String> f=i->  "Square of "+i+" is "+(i*i);
		System.out.println( f.apply(5));
		BiFunction<Integer,Integer,String> bf=(t,u)-> "sum is "+(t+u); 
		System.out.println( bf.apply(5,9));
	}

}
