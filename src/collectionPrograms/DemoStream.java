package collectionPrograms;

import java.util.List;

public class DemoStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=List.of(1,2,3,4,5,6,7,8,9,10);
		List<Integer> op=l.stream().filter(i->(i%2==0)).toList();
		System.out.println(l);
		System.out.println(op);
	}

}
