
public class App {
    public static void main(String[] args) throws Exception {
        ModeloCarro meuCarro = new ModeloCarro();
        meuCarro.setNmModelo("Sedan");
        meuCarro.setPrcMedio(30000, 0);
        meuCarro.setPrcMedio(32000, 1);
        meuCarro.setPrcMedio(35000, 2);

        meuCarro.calcMostLess();


        NumerosPrimos np = new NumerosPrimos();
        System.out.println(np.verificarPrimalidade(5));
        np.listarPrimos();
    }
}
