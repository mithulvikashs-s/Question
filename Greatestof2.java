
import java.util.Scanner;

class Greatestof2{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Firrst number : ");
        int n1=sc.nextInt();
        System.out.print("Enter Second number : ");
        int n2=sc.nextInt();

        if(n1>n2){
            System.out.print("Greatest number is "+n1);
        }
        else{
             System.out.print("Greatest number is "+n2);

        }
    }
}