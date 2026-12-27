public class Ex_01 {
    public static void main(String[] args) {
        Pessoa3 p1 = new Pessoa3("Carlos");
        Aluno2 a1 = new Aluno2("Leticia" , "ADS");
        Professor3 pr1 = new Professor3("Maria" , "POO");
        Pessoa3[] lista = { p1, a1, pr1 };
        for (Pessoa3 p : lista) {
            p.apresentar();
        }
    }
}

class Pessoa3 {
    String nome;

    Pessoa3(String n) {
        nome = n;
    }

    void apresentar() {
        System.out.println("Pessoa: " + nome);
    }
}

class Aluno2 extends Pessoa3 {
    String curso;

    Aluno2(String n, String c) {
        super(n);
        curso = c;
    }

    @Override
    void apresentar() {
        System.out.println("\nAluno(a): " + nome);
        System.out.println("Curso: " + curso);
    }
}

class Professor3 extends Pessoa3 {
    String dis;

    Professor3(String n, String d) {
        super(n);
        dis = d;
    }

    @Override
    void apresentar() {
        System.out.println("\nProfessor(a): " + nome);
        System.out.println("Disciplina: " + dis);
    }
}
