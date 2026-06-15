package collectionPrograms;

class Student2<T,V,U>{
	private T id;
	private V name;
	private U age;
	public Student2(T id,V name,U age) {
		this.id=id;
		this.name=name;
		this.age=age;
	}
	@Override
	public String toString() {
		return id+" "+name+" "+age;
	}
}
public class Generic {

	public static void main(String[] args) {
		Student2<Integer,String,Integer> s1=new Student2<>(105,"Raju",23);
		System.out.println(s1);
	}

}
