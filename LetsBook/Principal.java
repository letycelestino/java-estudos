import java.util.ArrayList;

public class Principal {
    public static void main(String[] args) {
        ArrayList<Livro> catalogo = new ArrayList<>();
        catalogo.add(new Livro("Por Trás do Seu Sorriso" , "Rylie Dark" , 188 , 0.00));
        catalogo.add(new CapaDura("Não É Ela" , "Mary Kubica" , 320 , 60.07));
        catalogo.add(new CapaNormal("Jantar Secreto" , "Raphael Montes" , 368 , 49.78));
        catalogo.add(new Ebook("Mentirosos" , "E.Lockhart" , 272 , 25.00));
        ArrayList<Livro> carrinho = new ArrayList<>();
        carrinho.add(catalogo.get(1));
        for (Livro l : catalogo) {
            l.exibir();
        }
        System.out.println("\nCARRINHO");
        for (Livro l : carrinho) {
            l.exibir();
        }
    }
}