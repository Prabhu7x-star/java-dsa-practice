package Programming;

class Student{
	private int id;
	private String name;
	private int age;
	public Student(int id, String name, int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
	@Override
	public boolean equals(Object obj) {
		if(obj==null) return false;
		if((obj instanceof Student)==false) return false;
		Student stuobj=(Student)obj;
		boolean res=this.id==stuobj.id 
				&& this.name.equals(stuobj.name) 
				&& this.age==stuobj.age;
		return res;
	}
}
public class ExampleofEqualsMethod {
	public static void main(String[] args) {
		Student s1=new Student(1,"Prabhu",22);
		Student s2=new Student(1,"Prabhu",22);
		Student s3=null;
		Student s4=new Student(2,"Prabhu",23);
		System.out.println(s1.equals(s3)+"\t"+s1.equals(s4)+"\t"+s1.equals(s2));
	}
}
