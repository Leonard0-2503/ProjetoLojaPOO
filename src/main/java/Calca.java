
public class Calca extends Produto {
   
    //Construtor
    public Calca(String nome, double preco, String tamanho, int quantidadeDeEstoque) {
        super(nome, preco, tamanho, quantidadeDeEstoque);
    }
    
    //Exibir Detalhes
    public String exibirDetalhes(){
        return "Calca"+super.exibirDetalhes();
    }
    
}
