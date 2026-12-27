public class Ex_02 {
    public static void main(String[] args) {
        Animal a1 = new Animal("Tigre");
        Cachorro c1 = new Cachorro("Nick");
        Gato g1 = new Gato("Pink");
        Animal[] lista = { a1, c1, g1 };
        for (Animal a : lista) {
            a.emitirSom();
        }
    }
}

class Animal {
    String nome;

    Animal(String n) {
        nome = n;
    }

    void emitirSom() {
        System.out.println("Animal: " + nome);
        System.out.println("Som genérico");
        
    }
}

class Cachorro extends Animal {

    Cachorro(String n) {
        super(n);
    }

    @Override
    void emitirSom() {
        System.out.println("\nAnimal: " + nome);
        System.out.println("Som: Au Au");
    }
}

class Gato extends Animal {

    Gato(String n) {
        super(n);
    }

    @Override
    void emitirSom() {
        System.out.println("\nAnimal: " + nome);
        System.out.println("Som: Miau");
    }
}