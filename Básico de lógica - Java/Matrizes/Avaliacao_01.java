import java.util.Scanner;                 // soma e média

public class Avaliacao_01 {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);
        int[][] matriz = new int[3][3];
        int soma = 0;
        double media;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = ent.nextInt();
            }
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                soma += matriz[i][j];
            }
        }
        media = (double) soma / 9;
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
    }
}