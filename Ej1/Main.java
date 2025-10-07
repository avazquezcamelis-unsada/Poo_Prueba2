public class Main {
    public static void main(String[] args) {
        ReproductorMultimedia reproductor = new ReproductorMultimedia("IntroJava.mp4");

        reproductor.play();   // inicia reproducción
        reproductor.bucle();  // reproduce en bucle
        reproductor.stop();   // detiene
    }
}
