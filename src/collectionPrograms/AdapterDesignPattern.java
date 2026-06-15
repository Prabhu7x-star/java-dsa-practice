package collectionPrograms;

//Abstraction
interface CarAbstract{
	String engine();
	void type();
	void gps();
	void safety();
}
//Adapter class
abstract class ImmatureCar implements CarAbstract{
	public void gps() {
		System.out.println("See the location on google gps");
	}
	public void safety() {
		System.out.println("Stop! Think! Act!");
	}
}
//3 Final Products
class Audi1 extends ImmatureCar{
	@Override
	public String engine() {
		return "v10 engine";
	}
	public void type() {
		System.out.println("Stylish");
	}
}
class Suzuki1 extends ImmatureCar{
	@Override
	public String engine() {
		return "v9 engine";
	}
	@Override
	public void type() {
		System.out.println("Affordable");
	}
	public void gps() {
		System.out.println("Suzuki gps");
	}
	public void safety() {
		System.out.println("Suzuki safety system");
	}
}
class Toyota1 extends ImmatureCar{
	@Override
	public String engine() {
		return "2JZ-GTE engine";
	}
	@Override
	public void type() {
		System.out.println("Reliable");
	}
}
public class AdapterDesignPattern {
	public static void main(String[] args) {
		ImmatureCar c1=new Toyota1();
		System.out.println(c1.engine());
		c1.safety();
		c1.gps();
		c1.type();
		System.out.println("\t");
		Suzuki1 c2=new Suzuki1();
		c2.safety();
		c2.gps();
		c2.type();
	}

}
