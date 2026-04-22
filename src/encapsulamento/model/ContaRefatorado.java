package encapsulamento.model;

public class ContaRefatorado {
    private int numero;
    private double saldo;
    private double limite;
    private ClienteRefatorado titular;

    public ContaRefatorado(int numero, double saldo, double limite, ClienteRefatorado titular){
        this.numero = numero;
        this.saldo = saldo;
        this.limite = limite;
        this.titular = titular;
    }

    public double depositar(double valor){
        if (valor < 0) {
            throw new IllegalArgumentException("Valor inválido");
        } else {
            return this.saldo += valor;
        }
    }


    public boolean sacar(double valor){
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        } 
        
        else if (valor > saldo + limite){
            return false;
        } 
        
        else {
            saldo -= valor;
            return true;
        }
    }

    public boolean transferir(ContaRefatorado destino, double valor){
        if ((saldo > 0) && (saldo >= valor)){
            this.saldo -= valor;
            destino.saldo += valor;
            return true;
        } 
        
        else return false;
        

    }


    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }


    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        if (limite < 0){
           throw new IllegalArgumentException("Valor inválido"); 
        } else this.limite = limite;
        
    }

    public ClienteRefatorado getTitular() {
        return titular;
    }

    public void setTitular(ClienteRefatorado titular) {
        this.titular = titular;
    }

    @Override
    public String toString() {
        return "Conta [numero=" + numero + ", saldo=" + saldo + ", limite=" + limite + ", titular=" + titular + "]";
    }

    
}
