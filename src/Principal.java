public class Principal {
    public static void main(String[] args) {

        Produto blusa = new Produto();
        blusa.setNome("Blusa de Alça");
        blusa.setPreco(19.99);
        blusa.setDesconto(10);

        blusa.aplicarDesconto();


    }
}