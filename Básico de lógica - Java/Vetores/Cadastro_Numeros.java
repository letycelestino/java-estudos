import java.util.Scanner;

public class Cadastro_Numeros {
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int [5]; 
        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
        }
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i]);
        }
    }
}