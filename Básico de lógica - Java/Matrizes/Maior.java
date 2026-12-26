import java.util.Scanner;

public class Maior {
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);
        
        int[][] matriz = new int[3][3];
        int maior = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print("Digite um número: ");
                matriz[i][j] = ent.nextInt();
                if (i == 0 && j == 0) {
                    maior = matriz[i][j];
                } else if (matriz[i][j] > maior) {
                    maior = matriz[i][j];
                }
            }
        }
        ent.close();
        System.out.print("MAIOR: " + maior);
    }
}