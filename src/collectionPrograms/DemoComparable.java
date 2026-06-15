package collectionPrograms;

import java.util.Arrays;


class Stud implements Comparable<Stud>{
	int id;
	String name;
	int marks;

	public Stud(int id, String name, int marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

	@Override
	public int compareTo(Stud o) {
		// TODO Auto-generated method stub
		return this.marks-o.marks;
	}
	
}
public class DemoComparable {

	public static void main(String[] args) {
		Stud[] s= {
				new Stud(1,"Prabhu",74),
				new Stud(2,"Raghu",89),
				new Stud(3,"Vicky",45)
		};
		Arrays.sort(s);
		for(Stud val:s)
			System.out.println(val);
	}

}
