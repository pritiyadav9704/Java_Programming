import java.util.Scanner;
public class CurrencyNotes{
	public static void main(String[] args){

		int amount;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the amount:");
		amount=sc.nextInt();
		int first=amount%10;
		int second=amount/10;
		int third=first%5;
		int forth=first/5;
		int fifth=third%1;
		int sixth=third/1;
		System.out.println("notes of 10:"+second);
		System.out.println("notes of 5:"+forth);
		System.out.println("notes of 1:"+sixth);
	}
}

		