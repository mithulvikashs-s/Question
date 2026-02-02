
import java.util.Scanner;

class perfect{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int ournum=num;
        int sum=0;

        for(int i=1;i<=num;i++){
            if(num%i==0){
                sum+=i;
            }
        }
        if(ournum==sum){
            System.out.println("Perfect");
        }else{
             System.out.println(" Not a Perfect");
        }

    }
}