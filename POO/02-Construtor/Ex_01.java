public class Ex_01 {
    public static void main(String[] args) {
        Aluno a1 = new Aluno("Leticia" , "ADS");
        Aluno a2 = new Aluno("Maria" , "Direito");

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

    Aluno(String n, String c) {
        nome = n;
        curso = c;
    }
}
