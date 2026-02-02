
import java.util.Scanner;

public class power {
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          int base=sc.nextInt();
          int pow=sc.nextInt();
          int power=1;

          for(int i=1;i<=pow;i++){
            power*=base;
          }

          System.out.println(power);

    }
  
}

