import java.util.Scanner;

public class ATM{
    public static void main(String args[]){
        int PIN=1234;//Fixed PIN
        int atmPin,i,choice,depositAmount,withdrawalAmount,successfullTransactions=0;
        double balance=10000;
        Scanner sc = new Scanner(System.in);
        
        //PIN checking up to 3 attempts
        for(i=1;i<=4;i++){
            if (i==4){
                System.out.println("Card Blocked");
                return;//Program exits after 3 failed attempts
            }
            System.out.print("Enter PIN: ");
            atmPin=sc.nextInt();
            if (atmPin==1234){
                System.out.println("Welcome!");//If the PIN matches user enters the transactions
                break;
            }
            else{
                System.out.println("Wrong PIN! - Atempts left:"+(3-i));
            }
        }

        //ATM menu and each case calculations
        do{
            System.out.println("Select a transaction from the menu(Choose the serial number):");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.printf("Balance: %.2f%n",balance);
                    successfullTransactions+=1;
                    break;
                case 2:
                    System.out.print("Enter Amount: ");
                    depositAmount=sc.nextInt();
                    if (depositAmount>0){
                        balance+=depositAmount;
                        System.out.println("Deposit Successfull.");
                        System.out.printf("New balance: %.2f%n",balance);
                        successfullTransactions+=1;
                    }
                    else{
                        System.out.println("Invalid deposit amount");
                    }
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    withdrawalAmount=sc.nextInt();
                    if (withdrawalAmount<0){
                        System.out.println("Can not withdraw negative amount!");
                        continue;
                    }
                    if ((withdrawalAmount%100)!=0){
                        System.out.println("This atm can not dispense change, amount should be multiple of 100!");
                        continue;
                    }
                    if (withdrawalAmount>20000){
                        System.out.println("Withdrawal amount should not be more than 20000 per transaction.");
                        continue;
                    }
                    if (withdrawalAmount<=balance){
                        System.out.println("Withdrawn: "+withdrawalAmount);
                        balance-=withdrawalAmount;
                        System.out.printf("New balance: %.2f%n",balance);
                        successfullTransactions+=1;
                    }
                    else{
                        System.out.println("Not enough balance to withdraw.");
                    }
                    break;
                case 4:
                    System.out.println("Number of successfull transactions in the current session:"+successfullTransactions);
                    System.out.printf("Final balance: %.2f%n",balance);
                    break;
                default:
                    System.out.println("Invalid choice");
                    break;
            }       
        }while(choice!=4);
        sc.close();
    }
}
