package collectionPrograms;

class MyException extends Exception{
	public MyException(String s) {
		super(s);
	}
}
public class DemoException {
	public static void main(String[] args)  {
		try {
			System.out.println(10/5);
			throw new MyException("You can't get it");
		} catch (MyException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Finally execute");
		}
	}
}
