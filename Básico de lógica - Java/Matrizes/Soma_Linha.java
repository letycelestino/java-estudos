import java.util.Scanner;

public class Soma_Linha {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int[][] matriz = new int[3][3];
        int SomaLinha = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = ent.nextInt();
                SomaLinha += matriz[i][j];
            }
            System.out.print("Soma da linha " + (i + 1) + ": " + SomaLinha );
            System.out.println();
            SomaLinha = 0;
        }
    }
}