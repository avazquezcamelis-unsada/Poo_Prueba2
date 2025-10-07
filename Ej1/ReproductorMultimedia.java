public class ReproductorMultimedia implements VideoClip {
    private String nombreClip;
    private boolean reproduciendo;

    public ReproductorMultimedia(String nombreClip) {
        this.nombreClip = nombreClip;
        this.reproduciendo = false;
    }

    @Override
    public void play() {
        if (!reproduciendo) {
            reproduciendo = true;
            System.out.println("Reproduciendo el clip: " + nombreClip);
        } else {
            System.out.println("El clip ya se está reproduciendo.");
        }
    }

    @Override
    public void bucle() {
        System.out.println("Reproduciendo en bucle infinito el clip: " + nombreClip);
    }

    @Override
    public void stop() {
        if (reproduciendo) {
            reproduciendo = false;
            System.out.println("Reproducción detenida del clip: " + nombreClip);
        } else {
            System.out.println("El clip no se estaba reproduciendo.");
        }
    }
}
