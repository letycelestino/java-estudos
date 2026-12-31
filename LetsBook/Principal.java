import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);
        ArrayList<Livro> catalogo = new ArrayList<>();
        catalogo.add(new CapaDura("Não É Ela" , "Mary Kubica" , 320 , 60.07));
        catalogo.add(new CapaNormal("Jantar Secreto" , "Raphael Montes" , 368 , 49.78));
        catalogo.add(new Ebook("Mentirosos" , "E.Lockhart" , 272 , 25.00));
        ArrayList<Livro> carrinho = new ArrayList<>();
        int num = 1;
        for (Livro l : catalogo) {
            System.out.print(num + "- ");
            l.exibir();
            System.out.println();
            num++;
        }
        System.out.print("Qual livro deseja adicionar ao carrinho? - ");
        int op = ent.nextInt();
        if (op >=1 && op <= catalogo.size()) {
            carrinho.add(catalogo.get(op - 1));

        } else {
            System.out.println("Opção não existente!");
        }

        System.out.println("\nCARRINHO");
        for (Livro l : carrinho) {
            l.exibir();
        }
    }
}