package animais;

public class Preguica extends Animal{

    public Preguica(String nome, Integer idade) {
        super(nome, idade);
    }

    public Preguica() {
    }

    @Override
    public void emitirSom() {
        System.out.println("*Bocejando*");
    }

    public void subirNaArvore(){
        System.out.println("Subindo...");
    }
}
