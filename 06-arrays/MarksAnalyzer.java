import java.util.Scanner;
import java.util.Arrays;
public class MarksAnalyzer{
    public static void main(String args[]){
       int n,i,students[],total=0,highest,lowest,pass=0,fail=0;
       double avg;
       Scanner sc=new Scanner(System.in);
       while(true){
        System.out.print("Enter number of students: ");
        n=sc.nextInt();//Size of the students array
        if(n<1){
            System.out.println("Invalid number of students");
        }
        else{
            break;
        }
       }
       students=new int[n];//
       for(i=0;i<n;i++){
        //An infanite loop asks for marks until the user gives valid marks
        while(true){
            System.out.print("Enter marks of "+ (i+1) +" student: ");
            students[i]=sc.nextInt();
            if(students[i]>0 && students[i]<=100){
                break;//The infanite loop breaks when user enters valid marks
            }
            else{
                System.out.println("Invalid marks!, Try again");
            }
        }
       }
       //Required calculations
       highest=students[0];//Initializing highest marks
       lowest=students[0];//Initializing lowest marks
       int highestPosition=0,lowestPosition=0;
       for(i=0;i<students.length;i++){
        total+=students[i];
        //Checking the student if pass or fail accordingly increasing the pass/fail count
        if(students[i]>=50){
            pass+=1;
        }
        else{
            fail+=1;
        }

        //Checking for the highest and lowest marks
        if(highest<students[i]){
            highest=students[i];
            highestPosition=i+1;
        }
        else if(lowest>students[i]){
            lowest=students[i];
            lowestPosition=i+1;
        }

       }

       avg=total/(double)students.length;

       int aboveAvgCount=0,target,targetPosition=Integer.MIN_VALUE;
       boolean found = false;
       //Taking a mark to search for, repeats until the user gives valid mark
       while(true){
            System.out.print("Enter a mark to search for: ");
            target=sc.nextInt();
            if(target>0 && target<=100){
                break;//The infanite loop breaks when user enters valid mark
            }
            else{
                System.out.println("Invalid mark!, Try again");
            }
        }

       //Checking number of students above average
       for(i=0;i<students.length;i++){
        if(students[i]>avg){
            aboveAvgCount+=1;
        }
       }

       //Searching for the target value
       for(i=0;i<students.length;i++){
        if(students[i]==target){
            found=true;
            targetPosition=i+1;
            break;
        }
       }

       //Printing the results
       System.out.printf("%-15s:  %S%n","Marks",Arrays.toString(students));
       System.out.printf("%-15s:  %d%n","Total",total);
       System.out.printf("%-15s:  %.2f%n","Average",avg);
       System.out.printf("%-15s:  %d (Student %d)%n","Highest",highest,highestPosition);
       System.out.printf("%-15s:  %d (Student %d)%n","Lowest",lowest,lowestPosition);
       System.out.printf("%-15s:  %d%n","Above average",aboveAvgCount);
       System.out.printf("%-15s:  %d%n","Passed",pass);
       System.out.printf("%-15s:  %d%n","Failed",fail);
       
       //Printing the position of student if target found, else not found
       if(found){
        System.out.printf("Searched %-6d:  Found at student %d%n",target,targetPosition);
       }
       else{
        System.out.printf("Searched %-6d: Not found%n",target);
       }

       //Printing the table
       for(i=0;i<students.length;i++){
        System.out.printf("Student %d :  %d - %s%n",i+1,students[i],students[i]>=50 ? "Pass":"Fail");
       }


    
    }
}