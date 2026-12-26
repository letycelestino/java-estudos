class Pessoa2 {
    String nome;
    int idade;

    Pessoa2(String n, int i) {
        nome = n;
        idade = i;
    }
}

class Aluno extends Pessoa2 {
    String curso;

    Aluno(String n, int i, String c) {
        super(n, i);
        curso = c;
    }
}

class Professor2 extends Pessoa2 {
    String disciplina;

    Professor2(String n, int i, String d) {
        super(n, i);
        disciplina = d;
    }
}

class Funcionario extends Pessoa2 {
    String cargo;

    Funcionario(String n, int i, String c) {
        super(n, i);
        cargo = c;
    }
}

public class Ex_02 {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Leticia" , 18 , "ADS");
        Professor2 p1 = new Professor2("Marcos" , 30 , "Java");
        Funcionario f1 = new Funcionario("Bruna" , 24 , "Auxiliar");

        System.out.println("Aluna: " + a1.nome);
        System.out.println("Idade: " + a1.idade);
        System.out.println("Curso: " + a1.curso);
        System.out.println();
        System.out.println("Professor: " + p1.nome);
        System.out.println("Idade: " + p1.idade);
        System.out.println("Disciplina: " + p1.disciplina);
        System.out.println();
        System.out.println("Funcionário(a): " + f1.nome);
        System.out.println("Idade: " + f1.idade);
        System.out.println("Cargo: " + f1.cargo);

    }
}