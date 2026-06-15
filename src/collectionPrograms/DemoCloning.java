package collectionPrograms;

public class DemoCloning {

	public static void main(String[] args) throws CloneNotSupportedException{
		Adress ad=new Adress(752068,"Nayagarh");
		Student s1=new Student(103,"Prabhu",ad);
		Student s2=s1.clone();
		s2.ad.location="Bhubaneswar";
		s2.name="Shakti";
		System.out.println(s1);
		System.out.println(s2);
	}

}
class Student implements Cloneable{
	int id;
	String name;
	Adress ad;
	@Override
	public Student clone() throws CloneNotSupportedException {
		Adress tempad=this.ad.clone();
		Student temp=new Student(this.id,this.name,tempad);
		return temp;
	}
	
	public Student(int id, String name, Adress ad) {
		this.id = id;
		this.name = name;
		this.ad = ad;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name +",  " + ad +  ", hashCode()="
				+ hashCode()  + "]";
	}
	
}
class Adress implements Cloneable{
	int pincode;
	String location;
	@Override
	public Adress clone() throws CloneNotSupportedException {
		return (Adress)super.clone();
	}
	@Override
	public String toString() {
		return "Adress [pincode=" + pincode + ", location=" + location + ", hashCode()="
				+ hashCode() + "]";
	}
	public Adress(int pincode, String location) {
		super();
		this.pincode = pincode;
		this.location = location;
	}
	
}