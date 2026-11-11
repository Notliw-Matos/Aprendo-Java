package Mod02.ex02;

public class SaldoInsuficiente extends RuntimeException{
    private double saldo = 200;
    public void SaldoInsuficienteException(double sacar){
        if(sacar > saldo){
            throw new IllegalArgumentException("Saldo R$" + saldo + " nao cobre o saque de R$" + sacar);
        }
        saldo -= sacar;
        System.out.println("saque feito com sucesso.");
    }
}