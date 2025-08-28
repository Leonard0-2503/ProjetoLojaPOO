public abstract class Produto {
    //ATRIBUTOS-NOME, PRECO, TAMANHO E QUANTIDADEDEESTOQUE
    
    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantidadeDeEstoque;
    
    //Construtor
    
    public Produto(String nome, double preco, String tamanho,
            int quantidadeDeEstoque){
        
        this.nome = nome;
        this.preco = preco;
        this.quantidadeDeEstoque = quantidadeDeEstoque;
    }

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

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeDeEstoque() {
        return quantidadeDeEstoque;
    }

    public void setQuantidadeDeEstoque(int quantidadeDeEstoque) {
        this.quantidadeDeEstoque = quantidadeDeEstoque;
    }
    
    //Método para diminuir estoque
    public boolean diminuirEstoque(int quantidade){
        if(quantidade>0 && quantidade <= this.quantidadeDeEstoque){
        int novoEstoque = this.quantidadeDeEstoque - quantidade;
        this.setQuantidadeDeEstoque(novoEstoque);
        return true;
        }else{
            System.out.println("Erro quantidade deve ser maior que zero");
            return false;
        }
        
    }
    //Método para repor estoque
    public void reporEstoque(int quantidade){
        if(quantidade>0){
            int novoEstoque=this.quantidadeDeEstoque + quantidade;
            this.setQuantidadeDeEstoque(novoEstoque);
    }else{
            System.out.println("Erro: a quantidade deve ser maior do que zero");
        }
    }
    //Método para exibir detalhes
    
    public String exibirDetalhes(){
        return "Nome:"+nome+", preço:"+String.format("%.2f", preco)+", quantidade"+quantidadeDeEstoque+", tamanho"+tamanho;
    }
}
