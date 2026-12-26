public class Ex_01 {
    public static void main(String[] args) {
        Produto p1 = new Produto("Caderno" , 20.55 , 2);
        Produto p2 = new Produto("Mochila" , 99.99 , 1);
        p1.setValor(-10);

        System.out.println("Produto: " + p1.nome);
        System.out.println("Valor: R$ " + p1.getValor());
        System.out.println("Quantidade: " + p1.quantidade);
        System.out.println("Valor a pagar: R$ " + p1.total());
        System.out.println();
        System.out.println("Produto: " + p2.nome);
        System.out.println("Valor: R$ " + p2.getValor());
        System.out.println("Quantidade: " + p2.quantidade);
        System.out.println("Valor a pagar: R$ " + p2.total());
    }
}

class Produto {
    String nome;
    private double valor;
    int quantidade;
    double total() {
        return quantidade * valor;
    }
    double getValor() {
        return valor;
    }
    void setValor(double v) {
        if (v > 0) {
            valor = v;
        }
    }

    Produto (String n, double v, int q) {
        nome = n;
        valor = v;
        quantidade = q;
    }
}