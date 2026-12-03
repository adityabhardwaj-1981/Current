import java.util.*;
public class O {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int num = sc.nextInt();
        if(num%10==0){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    
}
