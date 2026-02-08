public class Bank_Acc {
    String name;
    int accNo;
    double balance;

    Bank_Acc(){
        name = "NA";
        accNo = 0;
        balance = 0;
    }

    Bank_Acc(String name, int accNo, double balance){
        this.name = name;
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(int d){
        balance = balance + d;
        System.out.println("Money deposited successfully, Balance Remaining "+balance);
    }

    void withdraw(int w){
        if(balance - w >= 1000){
            balance = balance - w;
            System.out.println("Money Withdrawn, Balance remaining "+ balance);
        }
        else{
            System.out.println("Minimum balance of 1000 Rs must be maintained");
        }

    }

    void display(){
        System.out.println("Name of Account Holder - "+name);
        System.out.println("Account Number - "+accNo);
        System.err.println("Balance in Account -"+balance);
    }

    public static void main(String[] args) {
        Bank_Acc b1 = new Bank_Acc("Aryan", 52152,  500000);
        Bank_Acc b2 = new Bank_Acc();

        b1.deposit(5000);
        b1.withdraw(1000);
        b1.display();
        System.err.println();
        b2.display();
    }
}
