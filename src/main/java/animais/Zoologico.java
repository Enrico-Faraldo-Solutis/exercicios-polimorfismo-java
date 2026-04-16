package animais;

public class Zoologico {
    private Animal[] jaulas = new Animal[10];

    public Zoologico(Animal[] jaulas) {
        this.jaulas = jaulas;
    }

    public Zoologico() {
    }

    public Animal[] getJaulas() {
        return jaulas;
    }

    public void setJaulas(Animal[] jaulas) {
        this.jaulas = jaulas;
    }
}
