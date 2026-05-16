import exercicios.Utils;

public class App {
    public static void main(String[] args) throws Exception {
        double comissao = Utils.calcularPercentual(200.00f,20.00f);
        System.out.println(comissao);

        float novoValor = Utils.calcularAcrescimo(100.00f, 10.00f);
        System.out.println(novoValor);

        float valorDesconto = Utils.calcularDesconto(100.00f, 20.00f);
        System.out.println(valorDesconto);
    }
}  