import java.util.Scanner;
public class MaxOfThree2{
	public static void main(String[] args){
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter three numbers:");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
	
		a=a>b?a:b;
		a=c>a?c:a;
		System.out.println("Max is:"+a);
	}
}
