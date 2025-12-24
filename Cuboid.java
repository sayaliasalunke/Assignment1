import java.util.Scanner;
public class Cuboid{
	public static void main(String[] args){
	float l,b,h;
	double area,volume;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter length,breadth,height");
	l = sc.nextFloat();
	b = sc.nextFloat();
	h = sc.nextFloat();
	area = 2*(l*b+l*h+b*h);
	volume = l*b*h;
	System.out.println("area ="+area);
	System.out.println("volume ="+volume);
	
}
}