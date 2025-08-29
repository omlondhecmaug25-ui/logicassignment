import java.util.Scanner;
class Inputposi{

public static int askForPositiveNumber(){
Scanner sc=new Scanner(System.in);
int num;
do{

System.out.println("Enter a positive number:");
 num=sc.nextInt();

}while(num<=0);

return num;



}

public static void main(String[] args){

int no=askForPositiveNumber();
System.out.println("you entered a positive number:"+no);


}





}