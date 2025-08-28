public abstract class Pessoa {
    //atributos
    protected String nome;
    protected String cpf;
    protected Endereco endereco;//composisão - Pessoa "tem um" endereço
    //construtor
    public Pessoa(String nome, String cpf, Endereco endereco){
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }
    //getter setter
    public String getNome(){return nome;}
    public void setNome(String nome){this.nome = nome;}
    
    public String getCpf(){return cpf;}
    public void setCpf(String cpf){this.cpf = cpf;}
    
    public Endereco getEndereco(){return endereco;}
    public void setEndereco(Endereco endereco){this.endereco = endereco;}
    
    //metodo para exibir informação
    
    public String exibirDetalhes(){
        return "Nome: "+nome+", Cpf: "+cpf+",Endereço "+endereco.exibirDetalhes();
    }
}
