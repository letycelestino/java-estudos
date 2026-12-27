public class Principal {
    public static void main(String[] args) {
        Livro l1 = new Livro("Por Trás do Seu Sorriso" , "Rylie Dark" , 188 , 0.00);
        CapaDura cp1 = new CapaDura("Não É Ela" , "Mary Kubica" , 320 , 60.07);
        CapaNormal cn1 = new CapaNormal("Jantar Secreto" , "Raphael Montes" , 368 , 49.78);
        Ebook eb1 = new Ebook("Mentirosos" , "E.Lockhart" , 272 , 25.00);
        Livro[] lista = { l1, cp1, cn1, eb1 };
        for (Livro l : lista) {
            l.exibir();
        }
    }
}