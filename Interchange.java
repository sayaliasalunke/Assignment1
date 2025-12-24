import java.util.Scanner;
public class Interchange{
	public static void main(String[] args){
	int a,b,temp;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter 2 no: ");
	a = sc.nextInt();
	b = sc.nextInt();
	temp = a;
	a = b;
	b = temp;
	System.out.println("a ="+a);
	System.out.println("b ="+b);


}
}