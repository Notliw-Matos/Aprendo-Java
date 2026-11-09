package ex03;

import java.util.ArrayList;

public class ProdutoMain {
    public static void main(String[] args){
        ArrayList<ProdutosImutaveis> productList = new ArrayList<>();

        productList.add(new ProdutosImutaveis("Chá de prikito", 199.99));

        for(ProdutosImutaveis pi : productList){
            System.out.println(pi);
        }
    }
}
