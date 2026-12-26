import java.util.Scanner;

public class Soma_Coluna {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int[][] matriz = new int[3][3];
    
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = ent.nextInt();
            }
        }
        for (int j = 0; j < matriz[0].length; j++) {
            int somaColuna = 0;
            for (int i = 0; i < matriz.length; i++) {
                somaColuna += matriz[i][j];
            }
            System.out.println("Soma da coluna " + (j + 1) + ": " + somaColuna);
        }
    }
}