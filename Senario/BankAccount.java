package Senario;


/**
 * Write a description of class BankAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankAccount
{
    int AccountNumber;
    String AccountholdersName;
    double Balance;
    
    //constructor
    BankAccount(int AccountNumber, String AccountholdersName,int Balance)
    {
    
        this.AccountNumber=AccountNumber;
        this.AccountholdersName=AccountholdersName;
        this.Balance=Balance;
    }
    
    
    // For Deposit
    
    void deposit(double Amount)
    
    {
        Balance = Balance+Amount;
    }
    
    
    void withdraw(double WithdrawAmount)
    {
        if(WithdrawAmount<=Balance){
            Balance = Balance - WithdrawAmount;
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    
    
    //For Final Balance
    
    void finalBalance(){
        System.out.println("AccountNumber:"+AccountNumber+" \t" +"|"+"\t"+"AccountHoldersName:"+AccountholdersName+"\t"+"|"+"\t"+"Current Balance:"+Balance);
        System.out.println();
    }
}