import exercicios.Utils;

public class App {
    public static void main(String[] args) throws Exception {
        double comissao = Utils.calcularPercentual(200.00f,20.00f);
        System.out.println(comissao);
    }
}
