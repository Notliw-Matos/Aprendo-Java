package Mod02.ex01;

import java.util.ArrayList;
import java.util.Scanner;

public class EmailMain {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int flag = 1;

        do{
            try {

                System.out.println("Digite um email: ");
                String emailString = sc.nextLine();
                Email  mail = new Email(emailString);

            } catch (IllegalArgumentException e) {
                System.out.println("Erro ao criar email. Favor adicionar @.");
            }
        }while(flag != 0);

        System.out.println("Bloco finalizado.");

    }   
}
