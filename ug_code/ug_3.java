public class ug_2{
	public static void main(String [] args){
		double usd=50.0;
		double rate=84.0; //sample exchang rate(1 USD=84 INR)
		double inr=usd*rate;
		//System.out.println("$="+usd+" RS="+inr); //ans $=50.0 RS=4200.0
		//System.out.println("INR:"+inr); // ans INR:4200.0
		System.out.println("USD:"+usd+" RS:"+inr); // ans USD:50.0 RS:4200.0
	}
}