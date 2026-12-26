import java.util.Scanner;

public class Avaliacao_02 {                                // digitar 5 numeros, ordem dos numeros, ordem invertida, qtd posit, negat e zeros.
    public static void main (String[] args) {
        Scanner ent = new Scanner (System.in);

        int [] num = new int[5];
        int posit = 0;
        int negat = 0;
        int zero = 0;
        
        for (int i = 0; i < num.length; i++) {
            System.out.print("Digite um número: ");
            num[i] = ent.nextInt();
            if (num[i] > 0) {
                posit++; 
            } else if (num[i] < 0) {
                negat++;
            } else {
                zero++;
            }
        }
        ent.close();
        for (int i = 0; i < num.length; i++) {
            System.out.println(num[i] + ",");
        } 
        for (int i = num.length -1; i >= 0; i--) {
            System.out.println(num[i] + ",");
        } 
        System.out.println("Quantidade positivos: " + posit);
        System.out.println("Quantidade negativos: " + negat);
        System.out.println("Quantidade zeros: " + zero);
    }
}