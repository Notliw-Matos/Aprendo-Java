package ex02;

public class BankAccount {
    private double saldo = 0.0;

    public BankAccount(){
    }
    public BankAccount(double saldo){
        this.saldo = saldo;
    }
    public double getSaldo() {
        return saldo;
    }

    public boolean Sacar(double sacar){
        if(saldo >= sacar ){
            saldo = saldo - sacar;
            return true;
        }
        else
            return false;
    }

    public boolean Depositar(double depositar){
        if(depositar > 0){
            saldo = saldo + depositar;
            return true;
        }
        else
            return false;
    }
}
