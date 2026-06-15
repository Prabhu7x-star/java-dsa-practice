package collectionPrograms;

interface I1<T>{
	void m1(T value);
}
interface I2<T,U>{
	T m2(U value);
}
interface I3<T,U,V>{
	T m3(U value1,V value2);
}
public class GenericvsLambda {
	public static void main(String[] args) {
		I1<Integer> i1=a->System.out.println(a);
		i1.m1(10);
		I2<String,Double> i2=b->b.getClass().getSimpleName();
		System.out.println(i2.m2(15.2));
		I3<String,Integer,Integer> i3=(a,b)->"Multiplication of a and b is "+(a*b)+". Thank you Guys";
		System.out.println(i3.m3(23, 21));
	}
}
