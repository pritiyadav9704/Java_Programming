import java.util.Scanner;
public class TempFar{
	public static void main(String[] args){
		double f,celsius,kelvin;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the temperature in Fahrenheit:");
		f=sc.nextDouble();
		celsius=5/9*(f-32);
		kelvin=celsius+273.15;
		System.out.println("temperature in Celsius is:"+celsius);
		System.out.println("temperature in kelvin is:"+kelvin);
	}
}
