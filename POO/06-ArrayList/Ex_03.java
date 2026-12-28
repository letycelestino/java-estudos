import java.util.ArrayList;

public class Ex_03 {
    public static void main(String[] args) {
        ArrayList<Produtos> lista = new ArrayList<>();
        lista.add(new Produtos("Camiseta" , 20));
        lista.add(new Produtos("Calça" , 100));
        lista.add(new Produtos("Vestido" , 60));
        lista.add(new Produtos("Saia" , 30));

        System.out.printf(lista.get(1).nome + " - R$ %.2f%n%n" , lista.get(1).preco);

        lista.set(2, new Produtos("Sapato" , 50));

        lista.remove(0);

        for (Produtos p : lista) {
            System.out.printf(p.nome + " - R$ %.2f%n" , p.preco);
        }

        System.out.println("\nQuantidade de produtos: " + lista.size());
    }
}

class Produtos {
    String nome;
    double preco;

    Produtos(String nm, double pc) {
        nome = nm;
        preco = pc;
    }
}