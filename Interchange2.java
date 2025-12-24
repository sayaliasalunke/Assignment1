import java.util.Scanner;
public class Interchange2{
	public static void main(String[] args){
	int a,b;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter 2 no: ");
	a = sc.nextInt();
	b = sc.nextInt();
	
	a = a + b;
	b = a - b;
	a = a - b;
	System.out.println("a ="+a);
	System.out.println("b ="+b);
	System.out.println("Enter 2 no: ");
	a = a * b;
	b = a / b;
	a = a / b;
	System.out.println("a ="+a);
	System.out.println("b ="+b);


}
}