import java.util.Scanner;
public class BetweenTwo{
	public static void main(String[] args){
		int num1,num2,num3;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the three numbers");
		num1=sc.nextInt();
		num2=sc.nextInt();
		num3=sc.nextInt();
		if((num1<=num2 || num1>=num3)&&(num1>=num2|| num1<=num3)){
			System.out.println(+num1+"is between"+num2+"and"+num3+" ");
		}else{
			System.out.println("not in between");
		}
	}
}