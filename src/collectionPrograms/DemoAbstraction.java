package collectionPrograms;

interface Car{
	void drive();
	void gps();
	default void safety() {
		System.out.println("For safety purpose");
	}
}
abstract class ImatureProduct implements Car{
	 public void gps() {
		System.out.println("Google gps");
	}
}
class Audi extends ImatureProduct{
	public void drive() {
		System.out.println("v10 Engine");
	}
	public void gps() {
		System.out.println("Audi Google gps");
	}
	static void type() {
		System.out.println("Stylish");
	}
}
class Suzuki extends ImatureProduct{
	public void drive() {
		System.out.println("v9 Engine");
	}
	public void gps() {
		System.out.println("Suzuki Google gps");
	}
	static void type() {
		System.out.println("Cheap");
	}
}
class Toyota extends ImatureProduct{
	public void drive() {
		System.out.println("Marcoholo");
	}
	public void gps() {
		System.out.println("Toyota Google gps");
	}
	static void type() {
		System.out.println("Reliable");
	}
	public void safety() {
		System.out.println("Best Car for safety purpose, even terrorist are using");
	}
}
public class DemoAbstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1=new Audi();
		c1.drive();
		c1.gps();
		c1.safety();
		Audi a1=(Audi)c1;
		a1.type();
		System.out.println("\t");
		Car c2=new Suzuki();
		c2.drive();
		c2.gps();
		c2.safety();
		Suzuki s1=(Suzuki)c2;
		s1.type();
		System.out.println("\t");
		Car c3=new Toyota();
		c3.drive();
		c3.gps();
		c3.safety();
		Toyota t1=(Toyota)c3;
		t1.type();
		
	}

}
