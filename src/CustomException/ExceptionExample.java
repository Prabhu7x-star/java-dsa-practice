package CustomException;

import java.util.Scanner;

public class ExceptionExample {
//	public static void main(String[] args) throws InvalidAgeException {
//		Scanner sc=new Scanner(System.in);
//		int age=sc.nextInt();
//		User ui=new User();
//		ui.checkAge(age);
//	}
	
	public static void main(String[] args) {
User ui=new User();
try {
            ui.checkAge(16);
        }
        catch(InvalidAgeException e){
            System.out.println("Exception caught: "+e.getMessage());
        }
        try{
            ui.checkAge(21);
        }
        catch(InvalidAgeException e){
            System.out.println("Exception caught: "+e.getMessage());
        }
        
    }
}
class InvalidAgeException extends Exception{
	public InvalidAgeException(String mess) {
		super(mess);
	}
	
}
class User{
	public void checkAge(int age) throws InvalidAgeException {
		if(age>=18) {
			System.out.println("Access granted");
		}
		else {
			throw new InvalidAgeException("Age must be 18 or older");
		}
	}
}
