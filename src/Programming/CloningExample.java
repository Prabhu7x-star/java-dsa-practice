package Programming;

public class CloningExample {

	public static void main(String[] args) throws CloneNotSupportedException{
		CloningRectangle cr=new CloningRectangle(23, 10);
		CloningRectangle cr2=cr.clone();
		System.out.println(cr.hashCode()==cr2.hashCode());
		//what would be the output true or false ?comment
	}

}
