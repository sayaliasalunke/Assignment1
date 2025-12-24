import java.util.Scanner;
public class Numbers{
	public static void main(String[] args){
	int a,b;
	float am,hm;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter two numbers :");
	a = sc.nextInt();
	b = sc.nextInt();
	am = (a+b)/2;
	hm = (a*b)/(a+b);
	System.out.println("Arithmetic mean = "+am);
	System.out.println("Hrmonic mean = "+hm);	

}
}