public class NumerosPrimos {

    public boolean verificarPrimalidade(int num){
        if (num <= 1){return false;}

        for(int i = 2; i < num; i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }

    //lista os N primeiros numeros primos
    public void listarPrimos(int pico){
        int count = 0;
        for (int i = 0 ; count < pico ; i++){
            if(pico < 2) {
                System.out.println("Não há.");
                return;
            }
            if(verificarPrimalidade(i)){
                count++;
                System.out.println(count+"º número: "+i);
            }
        }
    }
}
