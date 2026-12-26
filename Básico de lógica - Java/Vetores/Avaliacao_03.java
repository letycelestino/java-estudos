import java.util.Scanner;                             //pesquisar quantas vezes um numero aparece

public class Avaliacao_03 {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int [10];
        int pesquisa;
        int vezes = 0;

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
        }
        System.out.print("Pesquise um número: ");
        pesquisa = ent.nextInt();
        for (int i = 0; i < num.length; i++) {
            if (num[i] == pesquisa) {
                vezes++;
            }
        }
        ent.close();
        System.out.print("Vezes: " + vezes);
    }
}