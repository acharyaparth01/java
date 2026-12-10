public class ug_2{
	public static void main(String [] args){
		double usd=50.0;
		double rate=84.0; //sample exchang rate(1 USD=84 INR)
		double inr=usd*rate;
		//System.out.println("$="+usd+" RS="+inr); //output1 $=50.0 RS=4200.0
		//System.out.println("INR:"+inr); //output2 INR:4200.0
		System.out.println("USD:"+usd+" RS:"+inr); //output3 USD:50.0 RS:4200.0
	}
}
