package ex02;

import java.util.Scanner;

public class BankMain {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        BankAccount bank = new BankAccount();

        double value, depositar, sacar;

        System.out.println("...banco...");
        System.out.println("Depositar:");
        depositar = sc.nextDouble();
        System.out.println(bank.Depositar(depositar));

        System.out.println("Sacar:");
        sacar = sc.nextDouble();
        System.out.println(bank.Sacar(sacar));

        System.out.println(bank.getSaldo());


    }
}
