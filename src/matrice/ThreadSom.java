package matrice;

public class ThreadSom extends Thread {

    private final int[] t;      // ligne de la matrice
    private final int index;    // numéro de la ligne traitée
    int som = 0;                // somme calculée par ce thread

    public ThreadSom(int[] t, int index) {
        super("T-Ligne-" + index);   // nom lisible du thread
        this.t = t;
        this.index = index;
    }

    @Override
    public void run() {
        System.out.println("[START] " + getName() + " -> traite la ligne " + index);

        for (int i = 0; i < t.length; i++) {
            som += t[i];
            try {
                // pause aléatoire courte (10 à 60 ms) pour voir l'entrelacement
                Thread.sleep(10 + (long) (Math.random() * 50));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println("[END]   " + getName() + " -> ligne " + index + " somme = " + som);
    }
}
