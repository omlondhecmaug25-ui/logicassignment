import java.util.Scanner;
class Sum{

public static void sumOfTwoNumbers(int a ,int b){
int c=a+b;
System.out.println("The sum of "+a+" and "+b+" is "+c);

}

public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter first no :");
int first=sc.nextInt(); 
System.out.println("Enter Second no :");
int second=sc.nextInt(); 
sumOfTwoNumbers(first,second);


}
}