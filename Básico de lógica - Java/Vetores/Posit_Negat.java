import java.util.Scanner;

public class Posit_Negat {
    public static void main(String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int [10];
        int posit = 0;
        int negat = 0;

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            if (num[i] > 0 ) {
                posit++;
            } else {
                negat++;
            }
        }
        ent.close();
        System.out.println("Quantidade positivos: " + posit);
        System.out.println("Quantidade negativos: " + negat);
    }
}