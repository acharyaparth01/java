import java.util.Scanner;

public class user{
	public static void main(String [] args)
	{
		Scanner scanner=new Scanner(System.in);
		
		System.out.println("enter your age:");
		int age=scanner.nextInt();
		
		System.out.println("enter your name:");
		String name=scanner.next();
		
		System.out.println("enter your height:");
		double height=scanner.nextDouble();
		
		System.out.println("you are" +age+ "years old.");
		System.out.println("your name" +name+ ".");
		System.out.println("your height" +height+ "meters.");
	}
}
/*
output 

enter your age:
20
enter your name:
parth
enter your height:
6.6
you are20years old.
your nameparth.
your height6.6meters.
*/
	
