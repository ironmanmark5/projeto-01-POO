package encapsulamento.app;

import encapsulamento.model.*;

public class AppRefatorado {
    public static void main(String[] args) throws Exception {

        ClienteRefatorado cli02 = new ClienteRefatorado("Ian", "333.333.333-33");

        ContaRefatorado con02 = new ContaRefatorado(002, 75000, 15000,  cli02);


        Endereco end03 = new Endereco("Limoeiros", 420);

        EnderecoImutavel endereco03 = new EnderecoImutavel("Limoeiros", 420);

        ClienteRefatorado cli03 = new ClienteRefatorado("Jones", "111.111.111-11", end03, endereco03);

        

        ContaRefatorado con03 = new ContaRefatorado(003, 200000, 50000,  cli03);

        System.out.println("\n" + cli02);
        System.out.println(con02);

        Endereco endExploit = cli03.getEndereco();
        endExploit.setRua("Rua Jacarandá");

        EnderecoImutavel ref = cli03.getEnderecoImutavel();
        ref.setRua("Rua Alterada");
        
        System.out.println(cli03.getEndereco().getRua());
        System.out.println(cli03.getEnderecoImutavel().getRua());
        
        // Não alterou acima



        /*

        conta1.numero = -1;
        conta1.saldo = -1_000_000;
        conta1.limite = -5_000_000;
        conta1.titular = null;

        cliente1.cpf = "";
        cliente1.nome = null;
        
        */
        // Não se consegue mais acessar cada atributo diretamente, por causa do encapsulamento.

        con02.depositar(5000);

        int valor = 85_000;

        if (con02.sacar(valor)){
            System.err.println("\nSaque efetuado");
        } else {
            System.out.println("\nSaque falhou");
        }

        System.out.println(con02);

        con03.transferir(con02, 100000);

        System.out.println("\n"+ "-".repeat(8) + "Mudanças — Exemplos " + "-".repeat(8) + "\n");
        System.out.println(cli02);
        System.out.println(con02);
        System.out.println("\n"+con03);
         
    }
}
