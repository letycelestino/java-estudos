import java.util.Scanner;

public class Soma {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int[][] matriz = new int[2][3];
        int soma = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = ent.nextInt();
                soma += matriz[i][j];
            }
        }
        ent.close();
        System.out.print("SOMA: " + soma);
    }
}