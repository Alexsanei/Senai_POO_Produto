public class mainProduto {
    public static void main(String[] args) {
        Produto produto = new Produto("Mouse HyperX PulseFire", 89.90, 57);

        produto.exibirInformacao();
        produto.vender(8);

        System.out.println("----------------------------------");
        
        produto.reabastecer(16);
        produto.exibirInformacao();
    }
}
