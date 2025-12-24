package Senario;


/**
 * Write a description of class main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
         public static void main(String[] args)
    {
        
        
        
        
       
        BankAccount ba1=new BankAccount(1200,"Amy",100000);
        BankAccount ba2=new BankAccount(1201,"James",900000);
        
        
        //For Deposit
        
        ba1.deposit(20000);
        ba2.deposit(5000);
        
        
        //For Withdraw
        
        
        ba1.withdraw(50000);
        ba2.withdraw(100000);
        
        
        
        //Display of Final Balance
        
        
        System.out.println("Final Balance");
        ba1.finalBalance();
        ba2.finalBalance();
        
        
        
        
        
        
       
        
        
        
        

        
        
        
        
       
        
        
        
        
        
        
        
            
        
        
        
        
        
        
        
        
        
        
        
        
        
       
        
        
        
        

        
    }

}