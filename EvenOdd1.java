import java.util.Scanner;
public class EvenOdd1{
	public static void main(String[] args){
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the numbers");
		num=sc.nextInt();
		String result=(num%2==0)?"even number":"odd number";
		System.out.println(result);
	}
}