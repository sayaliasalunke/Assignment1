import java.util.Scanner;
public class Distance{
	public static void main(String[] args){
	double x1,x2,y1,y2,distance;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter co-ordinates of x: ");
	x1 = sc.nextDouble();
	x2 = sc.nextDouble();
	System.out.println("Enter co-ordinates of y: ");
	y1 = sc.nextDouble();
	y2 = sc.nextDouble();
	distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
	System.out.println("Distance between two = "+distance);

}

}
