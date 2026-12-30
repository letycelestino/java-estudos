import java.util.Scanner;
import java.util.ArrayList;

public class Ex_04 {
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);
        ArrayList<Frutas> lista = new ArrayList<>();
        int op;
        do {
            System.out.println("\n************ MENU ***********");
            System.out.println("[1] - Cadastrar fruta");
            System.out.println("[2] - Listar");
            System.out.println("[3] - Buscar");
            System.out.println("[4] - Remover");
            System.out.println("[5] - Atualizar preço");
            System.out.println("[0] - Sair");
            System.out.print("\nDigite uma opção ou (0 para sair): ");
            op = ent.nextInt();
            ent.nextLine();
            switch (op) {
                case 1:
                    while (true) {
                        System.out.print("Nome da fruta ou digite (sair): ");
                        String nome = ent.nextLine();

                        if (nome.equals("sair")) {
                            break;
                        }

                        System.out.print("Preço: ");
                        double preco = ent.nextDouble();
                        ent.nextLine();

                        lista.add(new Frutas(nome, preco));
                    }
                        break;
                case 2:
                    for (Frutas f : lista) {
                        System.out.printf("\nCarrinho: %s - R$ %.2f%n", f.nome, f.preco);
                    }
                    break;
                case 3:
                    System.out.print("\n\nQual fruta deseja buscar? - ");
                    String busca = ent.nextLine();

                    boolean achou = false;

                    for (Frutas f : lista) {
                        if (f.nome.equalsIgnoreCase(busca)) {
                            System.out.printf("\nAqui: %s - R$ %.2f%n", f.nome, f.preco);
                            achou = true;
                        }
                    }
                    if (!achou) {
                        System.out.print("\nFruta não encontrada!");
                    }
                    break;
                case 4:
                    System.out.print("\nQual fruta deseja remover? - ");
                    String remover = ent.nextLine();

                    boolean removeu = lista.removeIf(f -> f.nome.equalsIgnoreCase(remover));

                    if (removeu) {
                        System.out.print("Removido!");
                    } else {
                        System.out.print("Item não encontrado!");
                    }

                    for (Frutas f : lista) {
                        System.out.printf("\nCarrinho: %s - R$ %.2f", f.nome, f.preco);
                    }
                    break;
                case 5:
                    System.out.println("Qual fruta deseja mudar o preço? - ");
                    String buscar = ent.nextLine();
                    boolean achei = false;
                    for (int i = 0; i < lista.size(); i++) {
                        if (lista.get(i).nome.equalsIgnoreCase(buscar)) {
                            System.out.print("Digite um novo preço: ");
                            double novoPreco = ent.nextDouble();
                            ent.nextLine();
                            lista.set(i, new Frutas(lista.get(i).nome, novoPreco));
                            achei = true;
                        }
                    }
                    if (!achei) {
                        System.out.println("Fruta não encontrada!");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (op != 0);
        ent.close();
    }
}



class Frutas {
    String nome;
    double preco;

    Frutas(String n, double p) {
        nome = n;
        preco = p;
    }
}