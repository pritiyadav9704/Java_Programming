import java.util.Scanner;
public class ValidTriangle{
	public static void main(String[] args){
		int a,b,c;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the three sides of triangle:");
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		if(a+b>c&&b+c>a&&c+a>b){
			System.out.println("Triangle is valid");
		}
		else{
			System.out.println("triangle is not valid");
		}
	}
}