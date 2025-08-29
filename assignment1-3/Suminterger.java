import java.util.Scanner;
class Suminterger{

public static void calculateSum(int no){
int sum=0;

for(int i=1;i<=no;i++){
sum=sum+i;
}

System.out.println("The sum of numbers from 1 to "+ no + " is: "+sum );


}
 

public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter a number : ");
int num=sc.nextInt();

 calculateSum(num);

}

}