package encapsulamento.model;

public class EnderecoImutavel {
    private String rua;
    private int num;

    public EnderecoImutavel(String rua, int num){
        this.rua = rua;
        this.num = num; 
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNum() {
        return num;
    }

    
}
