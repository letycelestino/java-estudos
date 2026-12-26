import java.util.Scanner;

public class Soma_Numeros {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int[] num = new int [5];
        int soma = 0;
        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            soma += num[i];
        }
        System.out.print("A soma de todos os números cadastrados é = " + soma);
    }
}