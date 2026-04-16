package animais;

public class Cachorro extends Animal{

    public Cachorro(String nome, Integer idade) {
        super(nome, idade);
    }

    public Cachorro() {
    }

    @Override
    public void emitirSom() {
        System.out.println("Au Au Au");
    }

    public void correr(){
        System.out.println("Correndo...");
    }
}
