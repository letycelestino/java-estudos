public class Ex_01 {
    public static void main(String[] args) {
        Professor p1 = new Professor("Carlos" , "Java");

        System.out.println("Professor(a): " + p1.nome);
        System.out.println("Disciplina: " + p1.disciplina);
    }
}

class Pessoa {
    String nome;

    Pessoa(String n) {
        nome = n;
    }
}

class Professor extends Pessoa {
    String disciplina; 

    Professor (String n, String d) {
        super(n);
        disciplina = d;
    }
}