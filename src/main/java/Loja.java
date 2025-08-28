
import java.util.ArrayList;


public class Loja implements ICadastro {
    
    //ATRIBUTOS
    private ArrayList<Cliente> clientes; 
    private ArrayList<Funcionario> funcionarios;
    private ArrayList<Venda> vendas;
    private Estoque estoque; 
    
    //CONSTRUTOR
    public Loja(){
        this.clientes = new ArrayList<>();
        this.funcionarios = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.estoque = new Estoque();
    }

    @Override
    public void cadastrarCliente(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep) {
        //CRIAR O OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        
        //CRIAR O OBJETO CLIENTE
        Cliente cliente = new Cliente(nome, cpf, endereco);
        
        //ADICIONAR O CLIENTE NA LISTA DE CLIENTES
        clientes.add(cliente);
        
        //Mensagem
        System.out.println("Cliente"+nome+"cadastrado com sucesso.");
    }

    @Override
    public void cadastrarFuncionario(String nome, String cpf, String rua, String numero, String bairro, String cidade, String estado, String cep, String cargo, double salario) {
        //CRIAR UM OBJETO ENDERECO
        Endereco endereco = new Endereco(rua, numero, bairro, cidade, estado, cep);
        
        //CRIAR O OBJETO FUNCIONARIO
        Funcionario funcionario = new Funcionario(nome, cpf, endereco, cargo, salario);
        
        //ADICIONAR O FUNCIONARIO NA LISTA DE FUNCIONARIOS
        funcionarios.add(funcionario);
        
        //Mensagem
        System.out.println("Funcionario"+nome+"Cadastrado com sucesso.");
    }

    @Override
    public void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeDeEstoque) {
        
        //INSTANCIAR A CAMISETA
        Camiseta camiseta = new Camiseta(nome, preco, tamanho, quantidadeDeEstoque);
        
        //ADICIONAR A CAMISETA NA LISTA DE CAMISETAS
        estoque.adicionarCamiseta(camiseta);
        
        //Mensagem
        System.out.println("Camiseta"+nome+"Cadastrado com sucesso");
    }

    @Override
    public void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeDeEstoque) {
        
        //CRIAR O OBJETO CALCA
        Calca calca = new Calca(nome, preco, tamanho, quantidadeDeEstoque);
        
        //CHAMAR O METODO CHAMAR CAMISETA
        estoque.adicionarCalca(calca);
        
        
        //Mensagem
        System.out.println("Calça"+nome+"Cadastrado com sucesso");
    }
    
    //Metodo realizar venda
    public void realizarVenda(Venda v){
        v.finalizarVenda(); //primeiro finalizamos a venda
        
        //verificar se a venda é valiza
        if(v.getTotal()>0){
            
        //adicionar a venda ao historico geral da loja
        this.vendas.add(v);
        
        //conectamos a venda ao cliente
        Cliente clienteDaVenda = v.getCliente();//obtem o cliente da venda/compra
        if(clienteDaVenda!=null){
            clienteDaVenda.adicionarCompra(v);
        //adicionando a venda ao historico do cliente
        }
            System.out.println("Venda registrada com sucesso no historico da loja e do cliente");
            System.out.println(v.exibirDetalhes());
        }
    }
    
    
    //Metodo para listar clientes
    public void listarClientes(){
        System.out.println("--- Lista de Clientes---");
        if(clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado");
            
        }else{
            for(Cliente c : clientes){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
    public void listasFuncionarios(){
        System.out.println("---Lista de Funcionarios---");
        if(funcionarios.isEmpty()){
            System.out.println("Nenhum funcionario cadastrado");
        }else{
            for(Funcionario f : funcionarios){
                System.out.println(f.exibirDetalhes());
            }
        }
    }
    public void listarVendas(){
        System.out.println("--Listas Vendas---");
        if(vendas.isEmpty()){
            System.out.println("Nenhuma venda cadastrada");
            
        }else{
            for(Venda v : vendas){
                System.out.println(v.exibirDetalhes());
            }
        }
    }
    
    //Metodo buscar cliente por cpf
    public Cliente buscarClientePorCpf(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        return null;
    }
    
    //Metodo buscar funcionario por cpf
    public Funcionario buscarFuncionarioPorCpf(String cpf){
        for(Funcionario f : funcionarios){
            if(f.getCpf().equals(cpf)){
                return f;
            }
        }
        return null;
    }
    //metodo para buscar camiseta por nome
    public Camiseta buscarCamisetaPorNome(String nome){
        return estoque.buscarCamisetaPorNome(nome);
    }
    //metodo para buscar calça por nome
    public Calca buscarCalcaPorNome(String nome){
        return estoque.buscarCalcaPorNome(nome);
    }
    //metodo para consultar estoque de Camisetas
    
    public void consultarEstoqueCamiseta(){
        estoque.consultarEstoqueCamisetas();
    }
    //metodo para consultar estoque de Calça
    
    public void consultarEstoqueCalca(){
        estoque.consultarEstoqueCalcas();
    }
    
    //metodo para repor camiseta
    public void reporEstoqueCamiseta(String nome, int  quantidade){
        estoque.reporEstoqueCamiseta(nome, quantidade);
    }
    //metodo para repor calça
    public void reporEstoqueCalca(String nome, int quantidade){
        estoque.reporEstoqueCalca(nome, quantidade);
    }
    
}

