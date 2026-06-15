package collectionPrograms;

public class Lcm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(lcmcall(15,6));
	}
	static int lcmcall(int x,int y) {
		return lcm(x,y,x>y?x:y,x>y?x:y);
		
	}
	static int lcm(int x,int y,int res,int max) {
		if((res%x==0) && (res%y==0) ) return res;
		return lcm(x,y,max,res+max);
	}

}
