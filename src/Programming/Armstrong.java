package Programming;

public class Armstrong {
	public static void main(String[] args) {
		int num=1634;
		int temp=num;
		int count=0;
		int sum=0;
		while(temp>0) {
			count++;
			temp/=10;
		}
		temp=num;
		while(temp>0) {
			int rem=temp%10;
			sum+=Math.pow(rem,count);;
			temp/=10;
		}
		if(num==sum)
			System.out.println("armstrong");
		else
			System.out.println("not!!!!!");
	}
}
