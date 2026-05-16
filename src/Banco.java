import conta.processos.*;
import java.util.ArrayList;

public class Banco {

    private String nome;
    private ArrayList<Conta> clientes = new ArrayList<>();

    public Banco(String nome){
        this.nome = nome;
    }

    public String getnome(){
        return this.nome;
    }

    public void cadastra_ClienteCorrente(String nome, String senha){
        ContaCorrente conta = new ContaCorrente(nome, senha);
        this.clientes.add(conta);
    }

    public void cadastra_ClientePoupanca(String nome, String senha){
        ContaPoupanca conta = new ContaPoupanca(nome, senha);
        this.clientes.add(conta);
    }

    public void transferencia(String remetente, String destinatario, String senha, double valor){
        if(cliente_existe(remetente) && cliente_existe(destinatario)){
            if(saque(remetente, valor))
                deposito(destinatario, valor);
        }

    }

    public boolean cliente_existe(String nome){
        for(Conta c : this.clientes){
            if(c.getNome().equalsIgnoreCase(nome))
                return true;
        }
        return false;
    }

    public void deposito(String nome, double valor){
        for(Conta c : this.clientes){
            if(c.getNome().equalsIgnoreCase(nome))
                c.deposito(valor);
        }
    }

    public boolean saque(String nome, double valor){
        boolean temSaldo = false;
        for(Conta c : this.clientes){
            if(c.getNome().equalsIgnoreCase(nome)) {
                c.saque(valor);
                return true;
            }
        }
        return false;
    }

    public void consulta_saldo(String nome){
        for(Conta c : this.clientes){
            if(c.getNome().equalsIgnoreCase(nome))
                System.out.println("O saldo de " + nome + " é de : (" + c.getSaldo() + ")");
        }
    }
}
