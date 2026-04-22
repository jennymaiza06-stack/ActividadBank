
package ec.edu.espoch.bank.datasource;


public class SavingAccounts  extends Accounts implements DaoSavingAccounts {
  
    @Override
    public boolean deposit(float value){
        return true;
    }       
    @Override        
    public boolean withdraw(float value){
        return true;
    }
    @Override    
    public boolean monthyStatement(){
        return true;  
    }
    @Override    
    public void print(){
        
    }
}
