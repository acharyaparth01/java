import java.util.Scanner;

public class uservalueget{
	public static void main(String [] args){
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter your age:");
		int age=scanner.nextInt();
		System.out.println("you are "+age+" years old.");
	}
}

/*
output

enter your age:
20
you are 20 years old.
*/
