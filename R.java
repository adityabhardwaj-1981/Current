import java.util.*;
public class R {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        int n = sc.nextInt();
        if(n>9&&n<100){
            System.out.println("The number is two digit");
        }else{
            System.out.println("The number is not two digit");
        }

    }
    
}
