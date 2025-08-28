import java.util.Scanner;
public class ProjetoExemplo_2B {
private static Scanner scanner = new Scanner(System.in);
public static void main(String[] args) {

    
}
private static void exibirMenu(){
    System.out.println("----------Menu da Loja de Roupa----------");
    System.out.println("Escolher uma opçao:");
    System.out.println("--------------------------------");
    System.out.println("1- Cadstrar cliente");
    System.out.println("2- Cadstrar Funcionario");
    System.out.println("3- Cadstrar camiseta no estoque");
    System.out.println("4- Cadastrar calca no Estoque");
    System.out.println("5- Realizar venda");
    System.out.println("6- Consultar estoque de camisa");
    System.out.println("7- Consultar estoque de calca");
    System.out.println("8- Repor estoque de camiseta");
    System.out.println("9- Repor estoque de calca");
    System.out.println("10- Listar clientes");
    System.out.println("11- Listar funcionarios");
    System.out.println("12- Listar vendas");
    System.out.println("13- Sair");
}
private static Endereco coletarDadosEndereco(){
    System.out.println("Rua:");
    String rua = scanner.netLine();
    System.out.println("numero:");
    String numero = scanner.nextLine();
    System.out.println("Bairro:");
    String bairro = scanner.nextLine();
    System.out.println("cidade:");
    String cidade = scanner.nextLine();
    System.out.println("estado:");
    String estado = scanner.nextLine();
    System.out.println("cep:");
    String cpf = scanner.nextLine();
    return new Endereco(rua, numero, bairro, cidade, estado, cpf);
}
private static void cadastrarCliente(){
    System.out.println("--------- Cadastro de Cliente----");
    System.out.println("nome:");
    String nome = scanner.nextLine();
    System.out.println("cpf:");
    String cpf = scanner.nextLine();
    Endereco endereco = coletarDadosEndereco(){
    loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(),endereco.getCpf());
}
private static void cadastrarFuncionario(Loja loja){
        System.out.println("---------- Cadastro  funcionario -------");
        System.out.println("nome:");
        String nome = scanner.nextLine();
        System.out.println("cpf:");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        System.out.println("cargo:");
        String cargo = scanner.nextLine();
        System.out.println("salario R$:");
        double salario = scanner.nextDouble();
        scanner.nextLine();
        loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(),endereco.getCpf());
    }
private static void cadastrarCamiseta(Loja loja){
    System.out.println("--------- Cadastro Camiseta no estoque----");
    System.out.println("nome:");
    String nome = scanner.nextLine();
    System.out.println("preco:");
    System.out.print("tamanho:");
    String tamanho = scanner.nextLine();
    String preco = scanner.nextLine();
    double preco = scanner.nextDouble();
        scanner.nextLine();
    loja.cadastrarCliente(nome, preco, tamanho, preco);

private static void cadastrarCalca(Loja loja){
    System.out.println("--------- Cadastro Calca no estoque----");
    System.out.println("nome:");
    String nome = scanner.nextLine();
    System.out.println("preco:");
    System.out.print("tamanho:");
    String tamanho = scanner.nextLine();
    String preco = scanner.nextLine();
    double preco = scanner.nextDouble();
        scanner.nextLine();
    loja.cadastrarCliente(nome, preco, tamanho, preco);
}
private static void reporEstoqueCamiseta(Loja loja){
    System.out.println("Repor estoque de camiseta");
    System.out.println("nome da camiseta:");
    String nome = scanner.nextLine();
    System.out.println("quantidade a repor:");
   int qtd = scanner.nextLine();
   scanner.nextLine();
   loja.reporEstoqueCamiseta(nome, qtd);
}
private static void reporEstoqueCalca(Loja loja){
    System.out.println("Repor estoque de calca");
    System.out.println("nome da calca:");
    String nome = scanner.nextLine();
    System.out.println("quantidade a repor:");
   int qtd = scanner.nextLine();
   scanner.nextLine();
   loja.reporEstoqueCalca(nome, qtd);
}
private static void realizarVenda(Loja loja){
    System.out.println("realizar nova venda");
    System.out.println("cpf do cliente:");
    String cpfCliente = scanner.nextLine():
    Cliente cliente = loja.buscarClientePorCpf(cpfCliente);
    if(cliente==null){
        System.out.println("erro: cliente com CPF "+cpfCliente+" nao encontrado.");
        return;
    }}
    System.out.println("cpf do funcionario:");
    String cpfFuncionario = scanner.nextLine();
    Funcionario funcionario = loja.buscarFuncionarioPorCpf(cpfFuncionario);
    if(funcionario==null){
        System.out.println("erro: funcinario com CPF "+cpfFuncionario+" nao encontrado.");
    }

    Venda venda = novaVenda(cliente, funcionario);
    do{
            System.out.println("Adicionar item na compra (1- Camiseta, 2 - calca:)");
            int tipoProduto = scanner.nextLine();
            scanner.nextLine();
            if(tipoProduto==1){
                System.out.println("nome da camiseta:");
                String nomeCamiseta= scanner.nextLine();
                Camiseta camiseta = loja.bucarCamisetaPorNome(nomeCamiseta);
                if(camiseta!=null){
                    System.out.println("Digite a quantidade:");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();
                    venda.adicionarCamiseta(camiseta, qtd);
                }else{System.out.println("erro: camiseta nao encotrada no estoque");
            }
            System.out.println("Adicionar item na compra (1- Camiseta, 2 - calca:)");
            int tipoProduto = scanner.nextLine();
            scanner.nextLine();
            if(tipoProduto==2){
                System.out.println("nome da calca:");
                String nomeCalca= scanner.nextLine();
                Calca calca = loja.bucarCalcaPorNome(nomeCalca);
                if(calca!=null){
                    System.out.println("Digite a quantidade:");
                    int qtd = scanner.nextInt();
                    scanner.nextLine();
                    venda.adicionarCalca(calca, qtd);
                }else{System.out.println("erro: camiseta nao encotrada no estoque");
            }
}while(continuar.equalsIgnoreCase("s"));
}
}