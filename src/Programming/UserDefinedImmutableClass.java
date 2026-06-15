package Programming;

final class Immutable{
	private final int id;
	private final String name;
	public Immutable(int id,String name) {
		this.id=id;
		this.name=name;
	}
	public Immutable updateData(int newid,String newname) {
		if(this.id==newid && this.name.equals(newname)) {
			return this;
		}
		return new Immutable(newid,newname);
	}
}
public class  UserDefinedImmutableClass {
	public static void main(String[] args) {
		Immutable i1=new Immutable(1, "Shakti");
		Immutable i2=i1.updateData(2, "Prabhu");
		Immutable i3=i1.updateData(1, "Shakti");
		System.out.println(i1.hashCode());
		System.out.println(i2.hashCode());
		System.out.println(i3.hashCode());
	}
}
