import java.util.Scanner;
public class Divisible1{
	public static void main(String[] args){
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		num=sc.nextInt();
		if(num%5==0 || num%7==0){
			System.out.println("number is divisible ");
		}
		else{
			System.out.println("number is not divisible");
		}
	}
}