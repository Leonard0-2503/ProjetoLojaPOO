
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Venda {
    //Atributos
    
    private Cliente cliente;
    private Funcionario funcionario;
    private ArrayList<Camiseta> camisetas;
    private ArrayList<Calca> calcas;
    private LocalDateTime data;
    private double total;
    
    //Construtor
    
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        this.camisetas = new ArrayList<>();
        this.calcas = new ArrayList<>();
        this.data = LocalDateTime.now();
        this.total = 0.0;
        
    }
    
    //Método Getter para total cliente e funcionario
    public double getTotal(){return total;}
    public Cliente getCliente(){return cliente;}
    public Funcionario getFuncionario(){return funcionario;}
    
    //metodos para add produto
    public void adicionarCamiseta(Camiseta c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant;i++){
                this.camisetas.add(c);
            }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"x "+c.getNome()+"Adicionada a venda");
        }else{
            System.out.println("Erro, não tem estoque"+c.getNome()+", Disponivel"+c.getQuantidadeDeEstoque());
        }
    }
    
    public void adicionarCalca(Calca c, int quant){
        if(c.diminuirEstoque(quant)){
            for(int i=0; i<quant;i++){
                this.calcas.add(c);
            }
            this.total+=c.getPreco()*quant;
            System.out.println(quant+"x "+c.getNome()+"Adicionada a venda");
        }else{
            System.out.println("Erro, não tem estoque"+c.getNome()+", Disponivel"+c.getQuantidadeDeEstoque());
        }
    }
    //Metodo para finalizar a venda
    public void finalizarVenda(){
        if(this.total>0){
            System.out.println("Venda finalizada! Total: R$"+
                    String.format("%.2f",total));
        }else{
            System.out.println("Venda cancelado pois nenhum item foi adicionado.");
        }
    }
    
    //Metodo exibir detalhes
    
    public String exibirDetalhes(){
       String dataFormatada = data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
       
       //cabeçalho do recibo
       String recibo = "==== RECIBO DE VENDA====\n";
       recibo+="Data: "+dataFormatada+"\n";
       recibo+="Cliente: "+cliente.getNome()+"\n";
       recibo+="Funcionario: "+funcionario.getNome()+"\n";
       recibo+="----------------------\n";
       recibo+="Itens:\n";
       
       //Verificar se tem algum item
       if(camisetas.isEmpty()&&calcas.isEmpty()){
           recibo+=" Sem itens na venda\n";
       }else{
           //adicionar cada camiseta no recibo
           for(Camiseta camiseta: camisetas){
               recibo+="- Camiseta: "+camiseta.getNome()+"-R$"+String.format("%.2f",
                       camiseta.getPreco())+"\n";
           }
           //Adicionar cada calça no recibo
           for(Calca calca: calcas){
               recibo+="Calça: "+calca.getNome()+"-R$"+String.format("%.2f",
                       calca.getPreco())+"\n";
           }
       }
       //adiciona o total no radapé
        recibo+="----------------------\n";
        recibo+="TOTAL: R$"+String.format("&.2f", total)+"\n";
        recibo+="======================\n";
       
       
        return recibo;
    }
}
