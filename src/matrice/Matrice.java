package matrice;

public class Matrice {

    static void affiche(int[][] t) {
        for (int i = 0; i < t.length; i++) {
            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        // Lire n depuis args ou prendre 10 par défaut
        int n = Integer.parseInt(args.length > 0 ? args[0] : "10");

        int[][] m = new int[n][n];
        int[] som = new int[n];

        // Remplissage aléatoire (0..9)
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = (int) (Math.random() * 10);

        System.out.println("=== Matrice " + n + "x" + n + " ===");
        affiche(m);

        System.out.println("\n=== Traces des threads ===");
        ThreadSom[] threadSoms = new ThreadSom[n];

        // Un thread par ligne
        for (int i = 0; i < n; i++) {
            threadSoms[i] = new ThreadSom(m[i], i);
            threadSoms[i].start();
        }

        // Attendre la fin de tous les threads
        for (int i = 0; i < n; i++) {
            threadSoms[i].join();
        }

        System.out.println("\n=== Résultats ===");
        int total = 0;
        for (int i = 0; i < n; i++) {
            som[i] = threadSoms[i].som;
            System.out.println("Ligne " + i + " -> " + som[i]);
            total += som[i];
        }

        System.out.println("Somme = " + total);
    }
}
