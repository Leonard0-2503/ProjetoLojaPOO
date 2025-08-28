public class Funcionario extends Pessoa {
    //atributos
    
    private String cargo;
    private double salario;
    
    //construtor
    public Funcionario(String nome, String cpf, Endereco endereco, String cargo, double salario) {
        super(nome, cpf, endereco);
        this.cargo = cargo;
        this.salario = salario;
        
    }
    
    //getter setter
    
    public String getCargo(){return cargo;}
    public void setCargo(String cargo){this.cargo = cargo;}
    
    public double setSalario(){return salario;}
    public void setSalario(double salario){this.salario = salario;}
    
    //metodo de exibir informações
    public String exibirDetalhes(){
        return super.exibirDetalhes()+ "cargo: "+cargo+", salario: "+salario;
    }
}
