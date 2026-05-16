import conta.processos.*;

public class Menu {


    private final Banco banco;
    private final Inputs inputs = new Inputs();

    public Menu(Banco banco){
        this.banco = banco;
    }
    public void menu_Inicial(){
        System.out.println("==============================================================");
        System.out.println("==================== Menu do " + this.banco.getnome() + "=========================");
        System.out.println("==============================================================");
        System.out.println("digite 1 : Cadastrar cliente");
        System.out.println("digite 2 : Consulta");
        System.out.println("digite 3 : Transferencia");
        System.out.println("digite 4 : Deposito e/ou Saldo");
        escolha_Inicial();
    }

    public void escolha_Inicial(){
        int escolha = inputs.lerInt();
        switch (escolha) {
            case 1:
                menu_Cadastro();
                break;
            case 2:
                menu_Consulta();
                break;
            case 3:
                menu_Tranferencia();
                break;
            case 4:
                menu_DepositoSaldo();
                break;
            default:
                menu_Inicial();
        }
    }

    public void menu_Cadastro(){
        System.out.println("==============================================================");
        System.out.println("==================== Menu de Cadastro =======================");
        System.out.println("==============================================================");
        String nome = inputs.lerString("Digite e nome da sua nova conta :");
        String senha = inputs.lerString("Digite sua senha : ");

        System.out.println("Digite 1 : Conta Poupanca.");
        System.out.println("Digite 2 : Conta Corrente.");
        int opcao = inputs.lerInt();

        if(opcao == 1){
            this.banco.cadastra_ClientePoupanca(nome, senha);
        }else if(opcao == 2) {
            this.banco.cadastra_ClienteCorrente(nome, senha);
        }else System.out.println("ERRO ===== OPCAO INVALIDA");
        menu_Inicial();
    }



    public void menu_Consulta(){
        System.out.println("==============================================================");
        System.out.println("===================== Menu de consulta =========================");
        System.out.println("==============================================================");
        System.out.println("Digite 1: Ver saldo da sua conta.");
        System.out.println("Digite 2: Ver se a conta existe neste Banco");
        int opcao = inputs.lerInt();
        if(opcao == 1) {
            String nome = inputs.lerString("digite seu nome pra saber o seu saldo : ");
            if (this.banco.cliente_existe(nome))
                this.banco.consulta_saldo(nome);
        }else if(opcao == 2){
            String nome = inputs.lerString("Digite seu nome pra saber se esta presente no banco : ");
            if(this.banco.cliente_existe(nome))
                System.out.println("Existe");
            else System.out.println("Nao Existe");
        }else System.out.println("xxxxxxxxxx OPCAO INVALIDA DIGITADA xxxxxxxxxx");

        menu_Inicial();
    }

    public void menu_Tranferencia(){
        System.out.println("==============================================================");
        System.out.println("===================== Menu de Transferencia ====================");
        System.out.println("==============================================================");
        String remetente = inputs.lerString("De qual conta vai sair o dinheiro ? : ");
        String senha = inputs.lerString("Digite a senha : ");
        String destinatario = inputs.lerString("Pra qual conta vai ser transferido ? : ");
        double valor = inputs.lerDouble("Qual valor ? : ");
        this.banco.transferencia(remetente, destinatario, senha, valor);
        menu_Inicial();
    }

    public void menu_DepositoSaldo(){
        System.out.println("==============================================================");
        System.out.println("================ Menu de Deposito e Saldo =======================");
        System.out.println("==============================================================");
        System.out.println("Digite 1 : Depositar");
        System.out.println("Digite 2 : Sacar");
        escolha_Deposito();
        menu_Inicial();
    }

    public void escolha_Deposito(){
        int escolha = inputs.lerInt();
        switch (escolha){
            case 1 : {
                String nome = inputs.lerString("Digite o nome da conta em que vc deseja depositar : ");
                double valor = inputs.lerDouble("Digite o valor a ser depositado : ");
                this.banco.deposito(nome, valor);
                menu_Inicial();
                break;
            }
            case 2 : {
                String nome = inputs.lerString("Digite o nome da conta que o dinheiro vai ser sacado : ");
                double valor = inputs.lerDouble("Digite o valor a ser sacado : ");
                this.banco.saque(nome, valor);
                menu_Inicial();
                break;
            }
            default:
                menu_Inicial();
        }
    }
}
