package encapsulamento.app;
import encapsulamento.model.*;

public class App {
    public static void main(String[] args) throws Exception {
        Cliente cliente1 = new Cliente("Zawacki", "555.555.555-55");

        Conta conta1 = new Conta(001, 33000.00, 7000.00, cliente1);

        System.out.println("\n" + cliente1);
        System.out.println(conta1);

        conta1.numero = -1;
        conta1.saldo = -1_000_000;
        conta1.limite = -5_000_000;
        conta1.titular = null;

        cliente1.cpf = "";
        cliente1.nome = null;
        
        System.out.println("\n"+ "-".repeat(8) + "Mudanças — Exemplos " + "-".repeat(8) + "\n");
        System.out.println(cliente1);
        System.out.println(conta1);
         
    }
}
