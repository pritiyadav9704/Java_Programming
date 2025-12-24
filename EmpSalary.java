import java.util.Scanner;
public class EmpSalary{
	public static void main(String[] args){
		double id,salary,homeSalary;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the employee id");
		id=sc.nextInt();
		System.out.println("enter the salary");
		salary=sc.nextDouble();
		homeSalary=(salary+(salary*0.10)+(salary*0.30)-(salary*0.05));
		System.out.println("homesalary is:"+homeSalary);
	}
}
		
