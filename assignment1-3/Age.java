import java.util.Scanner;
class Age{

public static void checkAgeCategory(int age){
if(age<18){
System.out.println("user is minor");
}
else if(age>=18 && age<60){
System.out.println("user is adult");
}
else if(age>=60 && age<100){
System.out.println("user is senior citizen");
}
else{
System.out.println("enter valid age");
}


}
public static void main(String[] args){

Scanner sc=new Scanner(System.in);
System.out.println("Enter your age :");
int num =sc.nextInt(); 
checkAgeCategory(num);

}

}