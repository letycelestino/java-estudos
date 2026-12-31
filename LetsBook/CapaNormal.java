public class CapaNormal extends Livro {
    CapaNormal(String t, String a, int p, double v) {
        super(t, a, p, v);
    }

    @Override
    double valorFinal() {
        return super.valorFinal() + 20;
    }

    @Override
    void exibir() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + paginas);
        System.out.printf("Valor: R$ %.2f%n" , getValor());
    }
}