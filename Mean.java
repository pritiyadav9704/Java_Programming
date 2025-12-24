import java.util.Scanner;
public class Mean{
	public static void main(String[] args){
		int am,hm,a,b;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the two numbers");
		a=sc.nextInt();
		b=sc.nextInt();
		am=(a+b)/2;
		hm=(a*b/(a+b));
		System.out.println("Arithmatic mean is:"+am);
		System.out.println("Harmonic mean is:"+hm);
	}
}