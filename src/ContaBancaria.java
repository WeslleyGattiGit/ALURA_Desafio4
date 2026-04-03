public class ContaBancaria {
    protected double saldo;

    public double consultarSaldo(){
        return this.saldo;
    }

    public void depositar(double valor){
        this.saldo += valor;
    }

    public void sacar(double valor){
        if(valor > this.saldo){
            System.out.println("Saldo inválido!");
        }else{
            this.saldo -= valor;
        }
    }
}
