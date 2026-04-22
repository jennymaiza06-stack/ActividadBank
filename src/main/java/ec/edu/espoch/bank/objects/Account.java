
package ec.edu.espoch.bank.objects;


public class Account {
    
protected  float balance;
protected int numberDeposits =0;
protected int numberWithdrawals =0;
protected float annualInterestRate;
protected float monthlyFee =0;


public Account(float balance, float annualInterestRate) {
    this.balance = balance;
    this.annualInterestRate = annualInterestRate;
}   
public float grtBalance(){
    return balance;
  
}
public void setBalance(float balance){
    this.balance = balance;
}
}
