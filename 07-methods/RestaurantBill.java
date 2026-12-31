import java.util.Scanner;
public class RestaurantBill{
    //creating all methods as static, because we can not call a non static method from a static context
    
    //showMenu method prints the menu
    static void showMenu(String[] items, double[] prices){
        System.out.println("===========Menu===========");
        for(int i=0;i<items.length;i++){
            System.out.printf("%d.  %-10s %.2f%n",(i+1),items[i],prices[i]);
        }
        System.out.println("==========================");
    }

    //readChoice method returns choice
    static int readChoice(Scanner sc,int max){
        int choice;
        System.out.print("Enter your choice(1-5): ");
        //loops until user gives a valid input
        while (true){
            choice=sc.nextInt();
            if(choice>=1 && choice<=max){
                break;
            }
            System.out.print("Invalid choice!, try again(1-5): ");
            
        }
        return (choice-1);
    }

    //readQuantity method returns quantity
    static int readQuantity(Scanner sc){
        int quantity;
        System.out.print("Quantity: ");
        while (true){
            quantity=sc.nextInt();
            if(quantity>0){
                break;
            }
            System.out.print("Quantity must be 1 or more, enter again: ");
        }
        return quantity;
    }

    //calculateLineTotal method returns price*quantity
    static double calculateLineTotal(double price, int quantity){
        return (price*quantity);
    }

    //calculateDiscount method returns 10% of the subtotal if it is 300 or more, else 0
    static double calculateDiscount(double subTotal){
        if(subTotal>=300){
            return (subTotal*0.1);
        }
        else{
            return 0;
        }
    }

    //calculateGst method returns 5% of the amount
    static double calculateGst(double amount){
        return (amount*0.05);
    }

    //calculateGst overloaded method returns specified rate % of the amount
    static double calculateGst(double amount,double rate){
        return (amount*(rate/100));
    }

    //printBill method calculates the final amount after discount and gst, then prints final bill
    static void printBill(String[] items,double[] prices,int[] quantities,double subTotal){
        double discount,amountAfterDiscount,afterGst,finalAmount;
        discount=calculateDiscount(subTotal);
        amountAfterDiscount=subTotal-discount;
        afterGst=calculateGst(amountAfterDiscount);
        finalAmount=amountAfterDiscount+afterGst;
        //final_Amount+=calculateGst(finalAmount,2);//extra 2% gst on serving quality food
        System.out.println("========= RESTAURANT BILL =========");
        for(int i=0;i<items.length;i++){
            if(quantities[i]>0){
                System.out.printf("%-10s  X %d  :  %.2f%n",items[i],quantities[i],calculateLineTotal(prices[i],quantities[i]));
            }
        }
        System.out.println("-----------------------------------");
        System.out.printf("%-14s %.2f%n","Subtotal",subTotal);
        System.out.printf("%-14s %.2f%n","Discount",discount);
        System.out.printf("%-14s %.2f%n","After discount",amountAfterDiscount);
        System.out.printf("%-14s %.2f%n","GST (5%)",afterGst);
        System.out.printf("%-14s %.2f%n","Total payable",finalAmount);
    }



    public static void main(String args[]){
        String[] items  = {"Idli", "Dosa", "Biryani", "Tea", "Coffee"};
        double[] prices = {40, 60, 180, 15, 25};
        Scanner sc=new Scanner(System.in);
        showMenu(items,prices);
        int choice,quantity,am=1;
        double subTotal=0;
        int[] quantities=new int[items.length];
        while(am==1){
            choice=readChoice(sc,items.length);
            quantity=readQuantity(sc);
            quantities[choice]+=quantity;
            double price=prices[choice];
            subTotal+=calculateLineTotal(price,quantity);
            System.out.print("Add more? (y/n): ");
            char more=sc.next().charAt(0);
            while(true){
                if(more=='Y' || more=='y'){
                    break;
                }
                else if(more=='N' || more=='n'){
                    am+=1;
                    break;
                }
            }

        }
        printBill(items,prices,quantities,subTotal);
        
   }
}