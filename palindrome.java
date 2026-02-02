
import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int ournum=num;
        int rev=0;
        while(num!=0){
            int d=num%10;
            rev=rev*10 +d;
            num/=10;
        }
        System.out.println(rev);
        if(ournum==rev){
        System.out.println(" yes palindrome");
        }else{
            System.out.println(" No its not a palindrome");
        }
    }
}
