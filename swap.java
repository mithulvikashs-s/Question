import java.util.*;
public class swap{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int f1=sc.nextInt();
        int s1=sc.nextInt();

        f1=f1+s1;
        s1=f1-s1;
        f1=f1-s1;

        System.out.println(f1);
        System.out.println(s1);

    }
}
