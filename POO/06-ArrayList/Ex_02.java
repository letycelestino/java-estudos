import java.util.ArrayList;

public class Ex_02 {
    public static void main(String[] args) {
        ArrayList<Pessoa> lista = new ArrayList<>();
        lista.add(new Pessoa("Luciano" , "Engenheiro"));
        lista.add(new Pessoa("Maria" , "Modelo"));
        lista.remove(0);
        for (Pessoa p : lista) {
            System.out.println(p.nome + " - " + p.profissao);
        }
        System.out.println("Quantidade de elementos: " + lista.size());
        System.out.println(lista.get(0).profissao);
    }
}

class Pessoa {
    String nome;
    String profissao;

    Pessoa(String n, String p) {
        nome = n;
        profissao = p;
    }
}