import java.util.ArrayList;

public class Ex_01 {
    public static void main(String[] args) {
        ArrayList<Aluno> lista = new ArrayList<>();
        lista.add(new Aluno("Letícia" , 18));
        lista.add(new Aluno("Marlene" , 19));
        for (Aluno a : lista) {
            System.out.println(a.nome + " - " + a.idade);
        }
    }
}

class Aluno {
    String nome;
    int idade;

    Aluno(String n, int i) {
        nome = n;
        idade = i;
    }
}

