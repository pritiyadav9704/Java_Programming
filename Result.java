import java.util.Scanner;
public class Result{
	public static void main(String[] args){
		int s1,s2,s3;
		double avg,total;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks of subject1");
		s1=sc.nextInt();
		System.out.println("enter the marks of subject2");
		s2=sc.nextInt();
		System.out.println("enter the marks of subject3");
		s3=sc.nextInt();
		
		total=s1+s2+s3;
		avg=total/3;
		System.out.println("total marks:"+total);
		System.out.println("average:"+avg);
		
		if(avg>=60){
			System.out.println("first class");
		}
		else if(avg>=50){
			System.out.println("second class");
		}
		else if(avg>=40){
			System.out.println("pass class");
		}
		else{
			System.out.println("fail");
		}
	}
}
		
