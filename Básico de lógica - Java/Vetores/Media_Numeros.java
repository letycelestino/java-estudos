import java.util.Scanner;

public class Media_Numeros {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int[5];
        int soma = 0;
        double media;

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            soma += num[i];
        }
        media = (double) soma / num.length;
        System.out.print("Média = " + media);
    }
}