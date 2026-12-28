import java.util.ArrayList;

public class Ex_02 {
    public static void main(String[] args) {
        ArrayList<Pessoa> lista = new ArrayList<>();
        lista.add(new Pessoa("Luciano" , "Engenheiro"));
        lista.add(new Pessoa("Maria" , "Modelo"));
        for (Pessoa p : lista) {
            System.out.println(p.nome + " - " + p.profissao);
        }
        System.out.println(lista.size());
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