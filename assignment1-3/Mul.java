import java.util.Scanner;
class Mul{

public static void printMultiplicationTable(int no){
for(int i =1;i<=10;i++){
System.out.println(no+"*"+i+"="+no*i);


}

}

public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.println("Enter a number :");
int num=sc.nextInt();
printMultiplicationTable(num);

}


}