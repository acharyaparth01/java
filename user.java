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
	