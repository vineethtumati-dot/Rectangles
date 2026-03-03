package moma;

public  class Bankaccount {
	

	long accountnumber;
    String accountholdername;
    double balance;
    
     void setvalues(long a_nr,String ac_nm,double b) {
         accountnumber =a_nr;
         accountholdername=ac_nm;
         balance=b;
        
     }
     
    double deposit(double a) {
    	 return  balance+=a;
    }
     double withdraw(double b) {
    	 return balance-=b;
    	 
     }
     void display() {
    	 System.out.println("account number : " + accountnumber +";   "+ 
         "account holder name : " + accountholdername +";   "+
         "balance : "+ balance);
     }
     public static void main(String []args) {
    	 Bankaccount obj=new Bankaccount();
    	 obj.setvalues(1234567, "vineeth", 500);
    	obj.deposit(200);
    	//obj.display();
    	obj.withdraw(300);
    	obj.display();
     }

	 
		
	 }
     

