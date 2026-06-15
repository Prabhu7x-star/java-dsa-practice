package STREAM;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

class PrimeTest{
	public static boolean isPrime(int n) {
		int count=0;
		for(int i=1;i<10;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) return true;
		return false;
	}
}
public class Stream_2 {

	public static void main(String[] args) {
		List<Integer> li=Arrays.asList(2,4,5,3,9,4);
		//sum of list
		int sum=li.stream()
				  .reduce(0,(a,b)->a+b);
		System.out.println(sum);
		
		//product of list
		int prod=li.stream().reduce(1, (a,b)->a*b);
		System.out.println(prod);
		//even no sum of list
		int evensum=li.stream()
				      .filter(i->i%2==0)
				      .reduce(0, (a,b)->a+b);
		System.out.println(evensum);
		
		//max no of list
		Optional<Integer> x=li.stream()
				              .max(Integer::compare);
		System.out.println(x.get());
		
		
		//Prime no
		/*List lv=li.stream().filter(PrimeTest::isPrime).sorted().toList();
		System.out.println(lv);*/
		
		li.stream().filter(PrimeTest::isPrime).sorted().forEach(System.out::println);

	}

}
