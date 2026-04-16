package animais;

public class ZoologicoTest {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Bob", 10);
        Cachorro cachorro1 = new Cachorro("Thor", 10);
        Cachorro cachorro2 = new Cachorro("Rex", 10);
        Cavalo cavalo = new Cavalo("Silver", 20);
        Cavalo cavalo1 = new Cavalo("Pé de pano", 20);
        Cavalo cavalo2 = new Cavalo("Azarado", 20);
        Preguica preguica = new Preguica("Sid", 42);
        Preguica preguica1 = new Preguica("Daniel", 42);
        Preguica preguica2 = new Preguica("Michel", 42);
        Preguica preguica3 = new Preguica("Rafael", 42);

        Animal[] animais = new Animal[]{cachorro, cachorro1, cachorro2,
        cavalo, cavalo1, cavalo2, preguica, preguica1, preguica2, preguica3};

        Zoologico zoologico = new Zoologico(animais);

        for (Animal animal : zoologico.getJaulas()){
            animal.emitirSom();
            if (animal instanceof Cachorro){
                ((Cachorro) animal).correr();
            }
            else if (animal instanceof Cavalo) {
                ((Cavalo) animal).correr();
            }
        }
    }
}
