package animais;

import java.util.ArrayList;
import java.util.List;

public class AnimalTest {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro("Caramelo", 10);
        Cavalo cavalo = new Cavalo("Silver", 18);
        Preguica preguica = new Preguica("Sid", 42);
        Veterinario veterinario = new Veterinario();

        List<Animal> animalList = new ArrayList<>();
        animalList.add(cachorro);
        animalList.add(cavalo);
        animalList.add(preguica);

        for (Animal animal : animalList){
            animal.emitirSom();
            veterinario.examinar(animal);
        }
    }
}
