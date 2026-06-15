package collectionPrograms;


class A extends Thread{
	public void run() {
		for(int i=1;i<=100;i++) {
			System.out.println("hii");
			try {
				Thread.sleep(5);
			} catch (InterruptedException e) {e.printStackTrace();}
		}
	}
}
class B extends Thread{
	public void run() {
		for(int i=1;i<=100;i++) {
			System.out.println("hello");
			try {
				Thread.sleep(3);
			} catch (InterruptedException e) {e.printStackTrace();}
		}
	}
}
public class DemoThread {

	public static void main(String[] args) throws InterruptedException {
		A obj1=new A();
		B obj2=new B();
		obj1.start();
		Thread.sleep(200);
		obj2.start();

	}

}
