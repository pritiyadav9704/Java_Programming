import java.util.Scanner;
public class LibraryFine{
	public static void main(String[] args){
		int fine=0;
		int days;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter numbers of days late");
		days=sc.nextInt();
		if(days<5){
			fine=days*2;
		}
		else if(days<=10){
			fine=days*5;
		}else{
			fine=days+10;
		}
		System.out.println("library fine is rs:"+fine);
	}
}
	