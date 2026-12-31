public class Ebook extends Livro {
    Ebook(String t, String a, int p, double v) {
        super(t, a, p, v);
    }

    @Override
    void exibir() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + paginas);
        System.out.printf("Valor: R$ %.2f%n" , getValor());
    }
}