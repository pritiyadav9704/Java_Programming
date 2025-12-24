import java.util.Scanner;
public class MaxOfThree{
	public static void main(String[] args){
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the three numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if(a>b)
			b=a;
		if(c>b)
			b=a;
		System.out.println("max is:"+b);
	}
}
