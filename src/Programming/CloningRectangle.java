package Programming;

public class CloningRectangle implements Cloneable{
	private int length;
	private int breadth;
	public CloningRectangle(int length,int breadth) {
		this.length=length;
		this.breadth=breadth;
	}
	@Override
	public String toString() {
		return "CloningRectangle [length=" + length + ", breadth=" + breadth + "]";
	}
	@Override
	public CloningRectangle clone() throws CloneNotSupportedException {
		return (CloningRectangle)super.clone();
	}
}
