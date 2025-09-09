import java.util.Scanner;
public class SumAndAvg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Three number:");
		int num1=sc.nextInt();
		int num2=sc.nextInt();
		int num3=sc.nextInt();
		int total=num1+num2+num3;
		System.out.println("Total="+total);
		int average=total/3;
		System.out.println("Average="+average);
		sc.close();
	}
}
