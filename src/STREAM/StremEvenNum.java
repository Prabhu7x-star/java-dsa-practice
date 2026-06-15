package STREAM;

import java.util.List;

public class StremEvenNum {
	public static void main(String[] args) {
		List<Integer> l=List.of(34,54,67,89,12,33,9);
		List<Integer> op=l.stream()
				          .filter(i->i%2==0)
				          .toList();
		System.out.println(op);

	}

}
