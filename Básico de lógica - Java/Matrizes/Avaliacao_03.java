import java.util.Scanner;                       // somar diagonal

public class Avaliacao_03 {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);
        int[][] matriz = new int[3][3];
        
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
        int somaDiagonal = 0;
        for (int i = 0; i < matriz.length; i++) {
           somaDiagonal += matriz[i][i];
        }
        System.out.print("SOMA DIAGONAL: " + somaDiagonal);
    }
}