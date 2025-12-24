import java.util.Scanner;
public class ProfitLoss{
	public static void main(String[] args){
		double sp,cp;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the cost price");
		cp=sc.nextDouble();
		System.out.println("enter the selling price");
		sp=sc.nextDouble();
		if(sp>cp){
			System.out.println("profit is:"+(sp-cp));
		}
		else if(cp>sp){
			System.out.println("loss is:"+(cp-sp));
		}
		else{
			System.out.println("no profit no loss");
		}
	}
}

		