public class Livro {
    String titulo;
    String autor;
    int paginas;
    private double valor;

    Livro(String t, String a, int p, double v) {
        titulo = t;
        autor = a;
        paginas = p;
        valor = v;
    }

    double getValor() {
        return valor;
    }

    void setValor(double v) {
        if (v > 60) {
            valor = v;
        }
    }

    double valorFinal() {
        if (getValor() >= 60) {
            return getValor() * 0.9;
        }
        return getValor();
    }

    void exibir() {
        System.out.println("*EBOOK DE BRINDE PELA PRIMEIRA COMPRA*");
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Páginas: " + paginas);
        System.out.printf("Valor: R$ %.2f%n" , valor);
        System.out.println("O E-Book chegará no email cadastrado!");
    }
}