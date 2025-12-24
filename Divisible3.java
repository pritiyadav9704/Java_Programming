import java.util.Scanner;
public class Divisible3{
	public static void main(String[] args){
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number");
		num=sc.nextInt();
		if(num%5==0){
			if(num%7==0){
				System.out.println("the number is divisible by both 5 and 7");
			}
			else{
				System.out.println("the number is divisible by 5 but not 7");
			}
			}else{
				System.out.println("the number is not divisible by 5");
			}
	}
} 