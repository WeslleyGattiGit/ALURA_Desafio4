public class Carro {
    private String nmModelo;
    private double[] prcMedio = new double[3];


    public void setNmModelo(String nmModelo){
        this.nmModelo = nmModelo;
    }

    public String getNmModelo(int i){
        return nmModelo;
    }

    public void setPrcMedio(double prcMedio, int i){
        this.prcMedio[i] = prcMedio;
    }

    public double getPrcMedio(int i){
        return prcMedio[i];
    }

    public void calcMostLess(){
        double most = prcMedio[0];
        double less = prcMedio[0];
        for(int i = 0; i < 3; i++){
            most = prcMedio[i] > most ? prcMedio[i] : most;
        }
        for(int i = 0; i < 3; i++){
            less = prcMedio[i] < less ? prcMedio[i] : less;
        }
        System.out.println("Maior: "+most+"\nMenor: "+less);
    }
    
}
