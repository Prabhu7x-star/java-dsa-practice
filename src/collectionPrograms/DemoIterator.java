package collectionPrograms;

import java.util.*;

public class DemoIterator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List l=new ArrayList();
		for(int i=1;i<=5;i++) {
			l.add(i);
		}
		System.out.println(l);
		Iterator it=l.iterator();
		while(it.hasNext()) {
			Integer i=(Integer)it.next();
			System.out.println(i);
		}
	}

}
