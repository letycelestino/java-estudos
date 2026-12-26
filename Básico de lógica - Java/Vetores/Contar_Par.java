import java.util.Scanner;

public class Contar_Par {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);
            
        int [] num = new int [8];
        int par = 0;

        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            if (num [i] % 2 == 0) {
                par++;
            }
        }
        ent.close();
        System.out.print("Quantidade de números pares: " + par);
    }
}