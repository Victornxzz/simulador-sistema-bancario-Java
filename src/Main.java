import conta.processos.*;

public class Main {
    public static void main(String[] args){
        Banco nubank = new Banco("Nubank");
        Menu menu = new Menu(nubank);
        menu.menu_Inicial();
    }
}
