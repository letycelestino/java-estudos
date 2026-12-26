public class Ex_01 {
    public static void main(String[] args) {
        Aluno a1 = new Aluno();
        a1.nome = "Leticia";
        a1.curso = "ADS";
        Aluno a2 = new Aluno();
        a2.nome = "Ana";
        a2.curso = "Direito";

        System.out.println(a1.nome);
        System.out.println(a1.curso);
        System.out.println();
        System.out.println(a2.nome);
        System.out.println(a2.curso);
    }
}

class Aluno {
    String nome;
    String curso;
}