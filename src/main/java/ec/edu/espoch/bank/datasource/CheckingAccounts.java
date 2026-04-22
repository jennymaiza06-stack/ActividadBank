
package ec.edu.espoch.bank.datasource;


public class CheckingAccounts extends Accounts implements DaoCheckingAccounts{
    
   @Override
   public boolean deposit(float value){
   return true;
}
    
    @Override
public boolean withdraw(float value){
    return true;

}
    @Override
public boolean monthlyStatement(){
    return true;
    
}  
    @Override
public void print(){
     return true;   
    }
}
