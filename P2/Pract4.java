package P2;
class bank{
    String acc_holder;
    private double balance;
    private int pin;

    public int getPin() {
        return pin;
    }

    public void setPin(int pin){
        this.pin=pin;
    }
   void deposit(int entered_pin,double amount){
        if(pin==entered_pin){
            balance+=amount;
            System.out.println("Amount Deposited Successfully");
        }else{
            System.out.println("Invalid pin");
        }
   }
    void withdraw(int entered_pin,double amount){
        if(pin==entered_pin){
            balance-=amount;
            System.out.println("Amount Deposited Successfully");
        }else{
            System.out.println("Invalid pin");
        }
    }
    void checkbalance(int entered_pin){
        if(pin==entered_pin){

            System.out.println("Amount Deposited Successfully");
        }else{
            System.out.println("Invalid pin");
        }
    }
}
public class Pract4 {
    public static void main(String[] args) {
        bank b=new bank();
        b.setPin(1234);
        b.deposit(1234,500.00);
        b.checkbalance(1234);
        b.withdraw(1234,500.00);
        b.checkbalance(1234);
//        System.out.println(e.id);
//        System.out.println(e.name);
//
//        e.setData(1234);
//        System.out.println(e.getData());
    }
}
