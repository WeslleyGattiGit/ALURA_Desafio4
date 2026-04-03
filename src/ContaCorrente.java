public class ContaCorrente extends ContaBancaria{
    private double tarifa = 15.00;
    public void cobrarTarifaMensal(){
        saldo -= tarifa;
    }
}
