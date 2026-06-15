package Programming;

class Officer{
	String name;
	String position;
	public Officer(String name, String position) {
		this.name = name;
		this.position = position;
	}
}
class Pradhan{
	String name;
	Officer sachiv;
	Officer sahayak;
	public Pradhan(String name, Officer sachiv, Officer sahayak) {
		this.name = name;
		this.sachiv = sachiv;
		this.sahayak = sahayak;
	}
}
public class AggregationExample {
	public static void main(String[] args) {
		Pradhan oldp=new Pradhan("SantiDevi", new Officer("Abhi","Sachiv"),
				new Officer("Bikash","Sahayak"));
		Pradhan newp=new Pradhan("KantiDevi",oldp.sachiv,oldp.sahayak);
		System.out.println(newp.name+" "+newp.sachiv.name+" "+newp.sahayak.name);
		oldp=null;
	}
}
