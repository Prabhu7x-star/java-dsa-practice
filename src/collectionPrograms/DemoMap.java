package collectionPrograms;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;

public class DemoMap {

	public static void main(String[] args) {
		Integer i=new Integer(10);
		Integer i2=new Integer(10);
		Map m=new IdentityHashMap();
		Test t=new Test();
		m.put(t,"abc");
		m.put(124, "def");
		m.put(i, "m");
		m.put(i, "h");
		m.put(null, 6);
		m.put(124, 5);
//		m.clear();
		t=null;
		System.gc();
		System.out.println(m);

	}

}
class Test{

	@Override
	public String toString() {
		return "Test [getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString()
				+ "]";
	}
	public void finalize() {
		System.out.println("Finalize");
	}
	
}
