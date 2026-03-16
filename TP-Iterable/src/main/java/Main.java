import java.util.Iterator;

public class Main {

    public static void main(String[] args) {
        Run run1 = null;
        Run run2 = null;
        Run run3 = null;
        Run run4 = null;

        //Création de 4 Runs différentes
        try {
            run1 = new Run("2021-03-20", "17:30:00", 50.16f);
            run2 = new Run("2021-03-21", "16:45:00", 25.12f);
            run3 = new Run("2021-03-25", "07:00:00", 30.0f);
            run4 = new Run("2021-03-26", "18:00:00", 26.35f);
        } catch(NegativeDurationException e) {
            e.printStackTrace();
        }

        //Création et Remplissage d'un RunSet
        RunSet set = new RunSet();
        set.addRun(run1);
        set.addRun(run2);
        set.addRun(run3);
        set.addRun(run4);

        System.out.println("=====Liste des Runs=====");
        // Affiche, en utilisant une boucle foreach, la liste des Run contenues dans set (le RunSet créé et rempli ci-dessus)
        // Boucle for-each grâce au fait que RunSet implémente Iterable<Run>.
        for (Run r : set) {
            System.out.println(r);
        }

        System.out.println("=====Liste des Runs de 30 minutes ou plus=====");
        // Affiche, sans utiliser de boucle foreach mais en utilisant un itérateur,
        // la liste des Run de plus de 30 minutes contenues dans set (le RunSet créé et rempli ci-dessus)
        Iterator<Run> longIterator = set.longRunsIterator();
        while (longIterator.hasNext()) {
            Run r = longIterator.next();
            System.out.println(r);
        }
    }
}

