package collectionPrograms;
import java.util.Enumeration;
import java.util.Vector;
//Only applicable for legacy class
public class DemoEnumeration {

	public static void main(String[] args) throws InterruptedException {
		Vector v=new Vector();
		for(int i=1;i<=9;i++) {
			v.addElement(i);
		}
		System.out.println(v);
		Enumeration e=v.elements();
		while(e.hasMoreElements()) {
			Integer i=(Integer)e.nextElement();
			System.out.println(i);
			Thread.sleep(3000);
		}
		
	}

}
