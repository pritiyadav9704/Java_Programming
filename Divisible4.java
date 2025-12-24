import java.util.Scanner;
public class Divisible4{
	public static void main(String[] args){
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		num=sc.nextInt();
		if(num%5==0){
			System.out.println("number is divisible by 5");
		}
		else if(num%7==0){
			System.out.println("number is divisible by 7");
		}else{
			System.out.println("number is not divisible by 5 and 7");
		}
	}
}
			