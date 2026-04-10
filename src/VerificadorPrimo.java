public class VerificadorPrimo extends NumerosPrimos{
    public void verificarSeEhPrimo(int numero){
            if(verificarPrimalidade(numero)){
                System.out.println("É um número primo.");
            }else{
                System.out.println("Não é um número primo!.");
            }
        }
}
