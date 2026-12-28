// Bonus problem - 2. Store marks of m subjects for each student in a 2D array and print each student's total.
// According to the description provided in readme.md file which states 3 subject marks in bonus problem statement, here i have made a small change that is instead of 3 subjects lets take m number of subjects
import java.util.Scanner;
public class MultipleMarks{
    public static void main(String args[]){
        int n,m,i,j,students[][],total;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of students: ");
        n=sc.nextInt();
        System.out.print("Enter Number of subjects: ");
        m=sc.nextInt();
        students=new int[n][m];//Initializing 2d array of rows n and columns m
        
        //Taking input
        for(i=0;i<n;i++){
            System.out.printf("Enter marks for Student %d: ",i+1);
            for(j=0;j<m;j++){
                    students[i][j]=sc.nextInt();
                    //this block is to reject everything on the line containing single or more bad values
                    if(students[i][j]<0 || students[i][j]>100){
                        System.out.println("Invalid marks, try again");
                        sc.nextLine();//Clear remaining numbers on that bad line
                        System.out.printf("Enter marks for Student %d: ",i+1);
                        j=-1;//Resets to 0 when the loop runs j++
                    }
            }
        }

        //Printing total marks of each student
        for(i=0;i<n;i++){
            total=0;
            for(j=0;j<m;j++){
                total+=students[i][j];
            }
            System.out.printf("Student %d total = %d%n",i+1,total);
        }
    }
}