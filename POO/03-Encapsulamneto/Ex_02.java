public class Ex_02 {
    public static void main(String[] args){
        Conta c1 = new Conta("Leticia" , 100.00);

        System.out.println("Titular: " + c1.titular);
        System.out.println("Saldo: R$ " + c1.getSaldo());

        c1.depositar(50);
        c1.sacar(30);
        c1.sacar(120);

        System.out.println("Saldo atual: R$ " + c1.getSaldo());

    }
}

class Conta {
    String titular;
    private double saldo;
    double getSaldo() {
        return saldo;
    }
    void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }
    void sacar(double valor) {
        if (valor <= saldo && valor > 0) {
            saldo -= valor;
        }
    }

    Conta (String t, double s) {
        titular = t;
        saldo = s;
    }

}