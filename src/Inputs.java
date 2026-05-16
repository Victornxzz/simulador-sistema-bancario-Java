import java.util.Scanner;

public class Inputs {

    private Scanner scanner = new Scanner(System.in);
    public int lerInt(String mensagem){
        System.out.println(mensagem);
        int aux = scanner.nextInt();
        scanner.nextLine();
        return aux;
    }

    public int lerInt(){
        int aux = scanner.nextInt();
        scanner.nextLine();
        return aux;
    }

    public double lerDouble(){
        double aux = scanner.nextDouble();
        scanner.nextLine();
        return aux;
    }

    public double lerDouble(String mensagem){
        System.out.println(mensagem);
        double aux = scanner.nextDouble();
        scanner.nextLine();
        return aux;
    }


    public String lerString(String mensagem){
        System.out.println(mensagem);
        return scanner.nextLine();
    }

}
