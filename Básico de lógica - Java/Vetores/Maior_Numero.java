import java.util.Scanner;

public class Maior_Numero {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int[] num = new int[5];
        int maior = num[0];

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();

            if (i == 0 || num[i] > maior) {
                maior = num[i];
            }
        }
        System.out.print("O maior número digitado foi: " + maior);
    }
}