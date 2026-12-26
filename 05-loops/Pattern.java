//Bonus 
import java.util.Scanner;

public class Pattern{
    public static void main(String args[]){
        int n,i,j;
        System.out.print("Enter n: ");

        Scanner sc = new Scanner(System.in);
        //Taking input
        n=sc.nextInt();

        //Handle negative input
        if (n<0){
            System.out.println("Invalid input");
            return;
        }

        //Logic
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}