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

    public void listarPrimos(){
        int count = 0;
        boolean primo = true;
        for(int talvezPrimo = 2; count < 10; talvezPrimo++){
            for(int x = 2; x < talvezPrimo; x++){
                if(talvezPrimo % x == 0){
                    primo = false;
                    break;
                }
            }
            if (primo){
                count++;
                System.out.println(count+"º número primos:      "+talvezPrimo);
            }else{primo = true;}

        }
    }
}
