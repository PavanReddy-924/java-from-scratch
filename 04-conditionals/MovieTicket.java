import java.util.Scanner;

public class MovieTicket{
    public static void main(String args[]){
        int age,day,seat,tickets;
        String name,seatType,dayType;
        double total,basePrice;
        Scanner sc=new Scanner(System.in);

        //Taking input
        System.out.print("Customer name: ");
        name=sc.nextLine();
        System.out.print("Age: ");
        age=sc.nextInt();
        System.out.print("Day (1=Monday,2=Tuesday,...,7=Sunday): ");
        day=sc.nextInt();
        System.out.print("Seat type (1=Silver,2=Gold,3=Platinum) choose among 3: ");
        seat=sc.nextInt();
        System.out.print("Number of tickets: ");
        tickets=sc.nextInt();

        //Input validity Check
        if(seat<0 || seat>3 || age<0 || day<1 || day>7){
            if (seat<1 || seat>3){
                System.out.println("Invalid seat type");
            }
            if(age<0){
                System.out.println("Invalid age");
            }
            if(day<1 || day>7){
                System.out.println("Invalid day");
            }
            return;
        }

        //Calculations
        //Set base price of the ticket according to seat type
        switch (seat){
            case 1:
                seatType="Silver";
                basePrice=150;
                break;
            case 2:
                seatType="Gold";
                basePrice=250;
                break;
            case 3:
                seatType="Platinum";
                basePrice=400;
                break;
            default:
                seatType="";
                basePrice=0;
                break;
        }

        //Applying age discounts - described in the readme
        if(age<5){
            basePrice=0;
        }
        else if(age>5 && age<13){
            basePrice*=0.5;
        }
        else if(age>60){
            basePrice*=0.7;
        }
        
        //Add surcharge if it is a weekend
        basePrice=switch(day){
            case 1,2,3,4,5 -> basePrice;
            case 6,7 -> basePrice+50;
            default -> basePrice;
        };

        total=basePrice*tickets;

        if (day==2){
            total*=0.8;
        }

        //Bonus enhanced switch to print day name
        switch (day){
            case 1:
                dayType="Monday";
                break;
            case 2:
                dayType="Tuesday";
                break;
            case 3:
                dayType="Wednesday";
                break;
            case 4:
                dayType="Thursday";
                break;
            case 5:
                dayType="Friday";
                break;
            case 6:
                dayType="Saturday";
                break;
            case 7:
                dayType="Sunday";
                break;
            default:
                dayType="";
        }

        //Displaying Result
        System.out.println("======= TICKET SUMMARY =======");
        System.out.printf("%-20s : %s%n","Customer",name);
        System.out.printf("%-20s : %s%n","Seat type",seatType);
        System.out.printf("%-20s : %s%n","Day",dayType);
        System.out.printf("%-20s : %d%n","Number of Tickets",tickets);
        System.out.printf("%-20s : %.2f%n","Total",total);
        System.out.println("==============================");

        
        
    
    }
}