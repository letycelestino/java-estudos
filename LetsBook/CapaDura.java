public class CapaDura extends Livro {
    CapaDura(String t, String a, int p, double v) {
        super(t, a, p, v);
    }

    @Override
    double valorFinal() {
        return super.valorFinal() + 20;
    }

    @Override
    void exibir() {
        System.out.println("\nCUPOM DE 10% DE DESCONTO EM COMPRAS A PARTIR DE R$ 60,00!");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + paginas);
        System.out.printf("Valor: R$ %.2f%n" , getValor());
        System.out.println("TAXA FRETE: R$ 20,00");
        System.out.printf("Valor total: R$ %.2f%n" , valorFinal());
        System.out.println("1 BRINDE SURPRESA");
    }
}