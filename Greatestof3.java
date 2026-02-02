
import java.util.Scanner;

class Greatestof3{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Firrst number : ");
        int n1=sc.nextInt();
        System.out.print("Enter Second number : ");
        int n2=sc.nextInt();
        System.out.print("Enter Third number : ");
        int n3=sc.nextInt();

        if((n1>n2) &&(n1<n3)){
            System.out.println("Greatest number is "+n1);
        }
        else if((n1<n2) && (n3<n2)){
             System.out.println("Greatest number is "+n2);

        }
        else{
            System.out.println("Greatest number is :" +n3);
        }
    }
}
