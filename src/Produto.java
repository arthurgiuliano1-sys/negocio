public class Produto {
    private String nome;
    private  double preco;
    private  double desconto;
    private double precoFinal;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public void aplicarDesconto(){

        precoFinal = preco - (preco/desconto);
        System.out.println(" A Blusca cussta R$" + preco + " com desconto de " + desconto + "% fica R$" + precoFinal);

    }
}
