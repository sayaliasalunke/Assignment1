import java.util.Scanner;
public class Cylinder{
	public static void main(String[] args){
	float radius,height;
	double area,volume;
	Scanner sc = new Scanner(System.in);

	System.out.println("Enter radius and height: ");
	radius = sc.nextFloat();
	height = sc.nextFloat();
	area = 2*3.14*radius*radius+2*3.14*radius*height;
	volume = 3.14*radius*radius*height;

	System.out.println("Surface area of cylinder: "+area);
	System.out.println("Volume of cylinder: "+volume);
	}

}