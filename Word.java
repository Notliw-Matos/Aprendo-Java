import java.util.Scanner;

public class Word{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Ola, digite seu nome:");
        String nome = scan.nextLine();

        System.out.println(nome + " digite a quantidade de Hello Words que você quiser:");
        int resposta = scan.nextInt();

        for(int i = 0; i <= resposta; i++)
            System.out.printf("Hello word, %s\n",nome);    
        scan.close();
        
    }
}