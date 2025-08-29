import java.util.Scanner;

class ScanClass
{    
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name = sc.nextLine();
		System.out.println("Enter your age:");
		int age =sc.nextInt();
System.out.println("Enter your height:");
double height=sc.nextDouble();
System.out.println("your name is :"+name+" your age is: "+age+" your height is :"+height);


       
    }
}