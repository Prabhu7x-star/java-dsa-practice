package STREAM;

import java.util.List;
import java.util.Optional;

public class Stream_1 {

	public static void main(String[] args) {
		List<Integer> l=List.of(1,6,4,17,8,13,2);
		//even nums
		List<Integer> op=l.stream()
				          .filter(i->i%2==0)
				          .map(n->n*2)
				          .toList();
		System.out.println(op);
		
		
	    //squre of nums
		List<Integer> op2=l.stream()
				           .map(n->n*n)
				           .toList();
		System.out.println(op2);
		
		
		//find first num greater than 10
		Optional<Integer> op3=l.stream()
				           .filter(i->(i>10))
				           .findFirst();
		System.out.println(op3.get());
		
		//square of even numbs in descending order
		List<Integer> l2=List.of(2,3,4,5,2,6,4,8);
		List<Integer> op31=l2.stream()
				            .distinct()
				            .filter(x->x%2==0)
				            .map(n->n*n)
				            .sorted((i,j)->j-i)
				            .toList();
		System.out.println(op31);

	}

}
