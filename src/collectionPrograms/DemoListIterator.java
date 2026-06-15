package collectionPrograms;

import java.util.ArrayList;
import java.util.ListIterator;

public class DemoListIterator {
	public static void main(String[] args) {
		ArrayList al=new ArrayList();
		for(int i=0;i<=6;i++) {
			//int n=new java.util.Scanner(System.in).nextInt();
			al.add(i);
		}
		System.out.println(al);
		ListIterator lt=al.listIterator();
		while(lt.hasNext()) {
				System.out.println(lt.nextIndex()+" ----- "+lt.next());
		}
		System.out.println(al);
		while(lt.hasPrevious()) {
			System.out.println(lt.previousIndex()+" ----- "+lt.previous());

				
	}
	}
}
