package conta.processos;

public class ContaPoupanca extends Conta {

    private double rendimento;

    public ContaPoupanca(String nome, String senha){
        setNome(nome);
        setSenha(senha);
    }

    public double getRendimento() {
        return rendimento;
    }

    public void setRendimento(double rendimento) {
        this.rendimento = rendimento;
    }

    public void rendimento_mensal() {
        deposito(getSaldo() * rendimento);
    }

    @Override
    public boolean saque(double valor){
        if((getSaldo() - valor) >= 0) {
            super.saque(valor);
            return true;
        }else System.out.println("Nao foi possivel fazer a operacao devido falta de saldo, estourando o cheque especial");
        return false;
    }
    @Override
    public void processo_FimDeMes(){
        rendimento_mensal();
    }
}
