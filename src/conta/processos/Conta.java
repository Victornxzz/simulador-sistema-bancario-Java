package conta.processos;
import java.util.ArrayList;

public abstract class Conta implements Saque, FimDeMes {

    private String nome = "sem usuario";
    private String senha = "sem senha";
    private double saldo = 0;
    private ArrayList<Double> historico = new ArrayList<>();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public double getSaldo() {
        return saldo;
    }

    public boolean saque(double valor){
        this.saldo -= valor;
        this.historico.add(valor);
        return true;
    }

    public void deposito(double valor){
        this.saldo += valor;
        this.historico.add(valor);
    }

    public void processo_FimDeMes(){
    }
}