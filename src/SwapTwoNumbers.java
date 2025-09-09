import java.util.Scanner;
public class SwapTwoNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Two numbers:");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int temp=0;
		temp=a;
		a=b;
		b=temp;
		System.out.println("A="+a+" B="+b);
		sc.close();
	}

}
