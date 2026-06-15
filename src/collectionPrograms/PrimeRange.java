package collectionPrograms;

import java.util.Scanner;

public class PrimeRange {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int s=sc.nextInt();
		int e=sc.nextInt();
		primeInRange(s,e);
	}
	public static void primeInRange(int start,int end) {
		for(int i=start;i<=end;i++) {
			if(isPrime(i))
				System.out.println(i);
		}
	}
	public static boolean isPrime(int n) {
		if(n<=1)
			return false;
		for(int i=2;i*i<=n;i++) {
			if(n%i==0)
				return false;
		}
		return true;
	}
}
