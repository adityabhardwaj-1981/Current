import java.util.*;
public class Q {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        int num = sc.nextInt();
        if(num%53==0){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    
}
