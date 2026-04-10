
public class App {
    public static void main(String[] args) throws Exception {
        ModeloCarro meuCarro = new ModeloCarro();
        GeradorPrimo gp = new GeradorPrimo();
        VerificadorPrimo vp = new VerificadorPrimo();
        meuCarro.setNmModelo("Sedan");
        meuCarro.setPrcMedio(30000, 0);
        meuCarro.setPrcMedio(32000, 1);
        meuCarro.setPrcMedio(35000, 2);

        meuCarro.calcMostLess();


        NumerosPrimos np = new NumerosPrimos();
        System.out.println(np.verificarPrimalidade(5));
        np.listarPrimos(7);
        vp.verificarSeEhPrimo(14);
        System.out.println(gp.gerarProximoNumeroPrimo(17));
    }
}
