import java.util.Scanner;                  // maior e menor num

public class Avaliacao_02 {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);
        int[][] matriz = new int[3][3];
        int maior = 0;
        int menor = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um num: ");
                matriz[i][j] = ent.nextInt();
                if (i == 0 && j == 0) {
                    maior = matriz[i][j];
                    menor = matriz[i][j];
                } else if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                } else if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                }
            }
        }
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("MAIOR: " + maior);
        System.out.println("MENOR: " + menor);
    }
}