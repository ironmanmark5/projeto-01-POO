package encapsulamento.model;

public class Cliente {
    public String nome;
    public String cpf;

    public Cliente(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
    }   


    public String getNome(){
        return this.nome;
    }

    public String getCpf(){
        return this.cpf;
    }

    @Override
    public String toString() {
        return "Cliente [nome=" + nome + ", cpf=" + cpf + "]";
    }

    
}
