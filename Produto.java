public class Produto {
    
    String nome;
    double preco;
    int quantidadeNoEstoque;

   
    public Produto(String nome, double preco, int quantidadeNoEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeNoEstoque = quantidadeNoEstoque;
    }

    
    public void vender(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para venda.");
        } else if (quantidade > quantidadeNoEstoque) {
            System.out.println("Quantidade insuficiente no estoque.");
        } else {
            quantidadeNoEstoque -= quantidade;
            System.out.println("Venda realizada: " + quantidade + " unidade(s).");
        }
    }

   
    public void reabastecer(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para reabastecimento.");
        } else {
            quantidadeNoEstoque += quantidade;
            System.out.println("Estoque reabastecido: " + quantidade + " unidade(s).");
        }
    }

   
    public void exibirInformacao() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeNoEstoque);
    }
}