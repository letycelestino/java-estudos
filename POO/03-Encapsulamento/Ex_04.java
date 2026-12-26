public class Ex_04 {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("Leticia" , 1000);

        System.out.println("Funcionário: " + f1.nome);
        System.out.printf("Salário: R$ %.2f%n" , f1.getSalario());

        f1.aumentar(10);

        System.out.printf("Novo salário: R$ %.2f%n" , f1.getSalario());
    }
}

class Funcionario {
    String nome;
    private double salario;
    double getSalario() {
        return salario;
    }
    void aumentar(double percentual) {
        if (percentual > 0) {
            salario = salario + salario * percentual / 100;
        }
    }

    Funcionario (String n, double s) {
        nome = n;
        salario = s;
    }
}