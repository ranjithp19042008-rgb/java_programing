//encapsulation
class encaps {
   private double bal;
   public void deposit(double amount){
    if(amount>0){
        bal = bal+amount;
        System.out.println("Amount Deposited:" + amount);
    }
    else{
        System.out.println("Invalid deposit amount");
    }
   } 
   public void withdraw(double amount){
    if(amount>0 && amount<=bal){
        bal = bal-amount;
        System.out.println("Amount withdraw:"+ amount);
    }
    else{
        System.out.println("Invalid withdraw amount");
    }
   }
   public void checkbal(){
    System.out.println("current balance:"+ bal);
   }
   public static void main(String[] args) {
       encaps e = new encaps();
       e.deposit(5000);
       e.withdraw(2000);
       e.checkbal();
   }

}
