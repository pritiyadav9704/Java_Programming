import java.util.Scanner;
public class CompareNum{
	public static void main(String[] args){
		int a,b;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the two numbers");
		a=sc.nextInt();
		b=sc.nextInt();
		if(a==b){
			System.out.println("numbers are equal");
		}
		else if(a>b){
			System.out.println(a+"is greater number");
			System.out.println(b+"is smaller number");

		}
		else if(a<b){
			System.out.println(a+" is smaller number");
			System.out.println(b+" is greater number");

		}
		else{
			System.out.println("number is invalid");
		}
	}
}  
				
