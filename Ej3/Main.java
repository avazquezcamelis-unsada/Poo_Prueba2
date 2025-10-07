public class Main {
    public static void main(String[] args) {
        Gato gato = new Gato();
        Perro perro = new Perro();
        RelojCucu reloj = new RelojCucu();

        hacerHablar(gato);
        hacerHablar(perro);
        hacerHablar(reloj);
    }

    // Método que hace hablar a cualquier objeto que implemente Hablador
    public static void hacerHablar(Hablador sujeto) {
        sujeto.hablar();
    }
}
