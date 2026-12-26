import java.util.Scanner;

public class Inverter {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int [5];

        for (int i = 0; i< num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
        }
        for (int i = 4; i >= 0; i--) {
            System.out.print(num[i] + ", ");
        }
    }
}