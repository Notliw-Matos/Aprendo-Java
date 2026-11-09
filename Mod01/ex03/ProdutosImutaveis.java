package ex03;

public class ProdutosImutaveis {
    private final String produto;
    private final double price;

    public ProdutosImutaveis(String produto, double price){
        this.produto = produto;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
    public String getProduto() {
        return produto;
    }

    public double comDesconto(double otherValue){
        double temp = otherValue * 0.2;
        otherValue = otherValue - temp;
        return otherValue;
    }

    @Override
    public String toString() {
        return "PRODUCT: " + produto + " | " + "\nPRICE: " + price + "\nPRICE WITH DESCONT: " + comDesconto(price);
    }
}
