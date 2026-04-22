package encapsulamento.model;

public class ClienteRefatorado {
    private String nome;
    private String cpf;
    private Endereco endereco;
    private EnderecoImutavel enderecoImutavel;

    public ClienteRefatorado(String nome, String cpf){
        this.nome = nome;
        this.cpf = cpf;
    }   

    public ClienteRefatorado(String nome, String cpf, Endereco enreco){
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = enreco;
    } 

    public ClienteRefatorado(String nome, String cpf, Endereco enreco, EnderecoImutavel enderecoImutavel){
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = enreco;
        this.enderecoImutavel = enderecoImutavel;
    } 

    public Endereco getEndereco(){
        return endereco;
    }

    public EnderecoImutavel getEnderecoImutavel(){
        return new EnderecoImutavel(enderecoImutavel.getRua(), enderecoImutavel.getNum());
    }

    public String getNome(){
        return this.nome;
    }

    public String getCpf(){
        return this.cpf;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public void setCpf(String cpf) {
        this.cpf = cpf;
    }


    @Override
    public String toString() {
        return "Cliente [nome=" + nome + ", cpf=" + cpf + "]";
    }

    
}
