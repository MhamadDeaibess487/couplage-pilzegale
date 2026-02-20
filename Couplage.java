import java.io.*;
import java.util.*;

class Couplage {

    public static void main(String [] args) {
        try {
            FileInputStream f = new FileInputStream(args[0]);
            Graphe g = new Graphe(f);

            int n = g.nombreSommets();
            if (n % 2 != 0) {
                System.out.println("Couplage impossible");
                return;
            }

            Arc[] A = g.arcs();
            int objectif = n / 2;

            boolean[] utilise = new boolean[n]; // false par défaut
            ArrayList<Arc> courant = new ArrayList<>();

            boolean ok = recherche(A, 0, objectif, utilise, courant);

            if (!ok) {
                System.out.println("Couplage non trouve");
                return;
            }

            System.out.print("Couplage trouve: ");
            for (int i = 0; i < courant.size(); i++) {
                System.out.print(courant.get(i).numero);
                if (i < courant.size() - 1) System.out.print(",");
            }
            System.out.println();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static boolean recherche(Arc[] A, int index, int objectif,
                            boolean[] utilise, ArrayList<Arc> courant) {

        // succès
        if (courant.size() == objectif) return true;

        // fin des arêtes
        if (index == A.length) return false;

        // coupe : pas assez d'arêtes restantes pour atteindre l'objectif
        int restantes = A.length - index;
        int besoin = objectif - courant.size();
        if (restantes < besoin) return false;

        // choix 1 : ne pas prendre A[index]
        if (recherche(A, index + 1, objectif, utilise, courant)) return true;

        // choix 2 : prendre A[index] si possible
        Arc a = A[index];
        int u = a.source;
        int v = a.destination;

        if (!utilise[u] && !utilise[v]) {
            utilise[u] = true;
            utilise[v] = true;
            courant.add(a);

            if (recherche(A, index + 1, objectif, utilise, courant)) return true;

            // backtracking
            courant.remove(courant.size() - 1);
            utilise[u] = false;
            utilise[v] = false;
        }

        return false;
    }
}
