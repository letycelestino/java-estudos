import java.util.Scanner;                                    // Soma, Média, Maior num, Menor num e qtd. de num pares

public class Avaliacao_01 {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int [4];
        int soma = 0;
        double media;
        int maior = 0;
        int menor = 0;  
        int pares = 0;

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            soma += num[i];
            if (i == 0) {
                maior = num[i];
            } else if (num[i] > maior) {
                maior = num[i];
            }
            if (i == 0) {
                menor = num[i];
            } else if (num[i] < menor) {
                menor = num[i];
            }
            if (num[i] % 2 == 0) {
                pares++;
            }
        }
        ent.close();
        media = (double) soma / num.length;
        System.out.println("SOMA = " + soma);
        System.out.println("MÉDIA = " + media);
        System.out.println("MAIOR NÚMERO = " + maior);
        System.out.println("MENOR NÚMERO = " + menor);
        System.out.println("QUANTIDADE PARES + " + pares);
    }
}