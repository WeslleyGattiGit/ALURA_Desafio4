public class GeradorPrimo extends NumerosPrimos{
    public int gerarProximoNumeroPrimo(int i){
        i++;
        while(!(verificarPrimalidade(i))){
            i++;
        }
        return i;
    }
}
