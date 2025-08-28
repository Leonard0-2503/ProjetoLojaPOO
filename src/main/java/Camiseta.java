public class Camiseta extends Produto{
    
    public Camiseta(String nome, double preco, String tamanho, int quantidadeDeEstoque) {
        super(nome, preco, tamanho, quantidadeDeEstoque);
    }
    
    //Exibir Detalhes
    public String exibirDetalhes(){
        return "Camiseta:"+super.exibirDetalhes();
        
    }
}
