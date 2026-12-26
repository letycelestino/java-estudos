public class Ex_03 {
    public static void main(String[] args) {
        Livro l1 = new Livro("Não é ela" , 313);
        l1.setPaginas(-5);
        
        System.out.println("Título: " + l1.titulo);
        System.out.println("Páginas: " + l1.getPaginas());
    }
}

class Livro {
    String titulo;
    private int paginas;
    int getPaginas() {
        return paginas;
    }
    void setPaginas(int p) {
        if (p > 0) {
            paginas = p;
        }
    }

    Livro (String t, int p) {
        titulo = t;
        paginas = p;
    }
}