import java.util.Scanner;
public class Areaofcricle{
	public static void main(String[] args){

	double radius,area,cricumference;
	Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius:");
	radius = sc.nextDouble();
	area = 3.14*radius*radius;
	cricumference = 2*3.14*radius;
	System.out.println("area = "+area);
	System.out.println("Cricumference = "+cricumference);
}


}