package conta.processos;

public class ContaCorrente extends Conta {

    private double cheque_especial = -100;
    private double custo_mensal = 60.99;

    public ContaCorrente(String nome, String senha){
        setNome(nome);
        setSenha(senha);
    }

    @Override
    public boolean saque(double valor){
        if((getSaldo() - valor) >= this.cheque_especial){
            super.saque(valor);
            return true;
        } else System.out.println("Nao foi possivel fazer a operacao devido falta de saldo, estourando o cheque especial");
        return false;
    }


    public void setCheque_especial(double cheque_especial) {
        this.cheque_especial = cheque_especial;
    }

    @Override
    public void processo_FimDeMes(){
        saque(custo_mensal);
    }
}


