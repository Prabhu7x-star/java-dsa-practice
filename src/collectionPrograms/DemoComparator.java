package collectionPrograms;

import java.util.Arrays;
import java.util.Comparator;

class NameCompare implements Comparator<Stud>{

	@Override
	public int compare(Stud o1, Stud o2) {
		return o1.name.compareTo(o2.name);
	}
	
}
class IdCompare implements Comparator<Stud>{

	@Override
	public int compare(Stud o1, Stud o2) {
		return o1.id-o2.id;
	}
	
}
class MarkComapre implements Comparator<Stud>{

	@Override
	public int compare(Stud o1, Stud o2) {
		return o1.marks-o2.marks;
	}
	
}
public class DemoComparator {

	public static void main(String[] args) {
		Stud[] s= {
				new Stud(1,"Prabhu",74),
				new Stud(2,"Raghu",89),
				new Stud(3,"Vicky",45)
		};
		Arrays.sort(s,new MarkComapre());
		for(Stud val:s)
			System.out.println(val);
	}

}
