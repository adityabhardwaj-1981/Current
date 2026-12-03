import java.util.*;
public class M {
   public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number");
    int num = sc . nextInt();
            if(num%2==0&&num%3==0&&num%7==0){
                System.out.println("The number is divisible by 2,3 and 7"); 

    }else{
        System.out.println("The number is not divisible by 2,3 and 7");
    }
   } 
}
