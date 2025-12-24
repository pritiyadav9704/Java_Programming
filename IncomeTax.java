import java.util.Scanner;
public class IncomeTax{
	public static void main(String[] args){
		double salary,tax;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the Salary");
		salary=sc.nextDouble();
		if(salary<150000){
			tax=0;
		}
		else if(salary<=300000){
			tax=salary*0.20;
		}
		else
		{
			tax=salary*0.30;
		}
		System.out.println("income tax is:"+tax);
	}
}