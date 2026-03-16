import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * @overview Un RunSet représente un ensemble non-borné de Run, qui ne contient pas de doublons
 * Ils sont mutables.
 *
 * @derivedfield size (Integer) - Nombre de courses dans l'ensemble
 *
 * @invariant size = #this
 */
public class RunSet implements Iterable<Run> {
    private ArrayList<Run> ensembleCourses;
    /**
     * FA(c) = { c.ensembleCourses.get(i) | 0 <= i < c.ensembleCourses.size() }
     *
     * IR(c) = c.ensembleCourses != null &&
     *         pour tout i, j tels que: 0 <= i < j < c.ensembleCourses.size(),
     *         c.ensembleCourses.get(i).equals(c.ensembleCourses.get(j)) == false (i.e. pas de doublons)
     */

    /**
     * @effects initialize this à l'ensemble vide
     */
    public RunSet() {
        this.ensembleCourses = new ArrayList<Run>();
    }

    /**
     * @return true si r fait partie de this, false sinon
     */
    public boolean contains(Run r) {
        return this.ensembleCourses.contains(r);
    }

    /**
     * @requires r != null
     * @modifies this
     * @effects si r ne fait pas partie de this, alors this_post = this U { r }
     */
    public void addRun(Run r) {
        if(this.contains(r))
            return;

        this.ensembleCourses.add(r);
    }

    /**
     * @modifies this
     * @effects this_post = this \ { r }
     */
    public void remove(Run r) {
        this.ensembleCourses.remove(r);
    }

    /**
     * @return this.size
     */
    public int nbRuns() {
        return this.ensembleCourses.size();
    }

    public String toString() {
        return "RunSet: " + this.ensembleCourses.toString();
    }

    public boolean repOk() {
        if(this.ensembleCourses == null)
            return false;

        for(int i = 0; i < this.ensembleCourses.size(); i++) {
            for(int j = 0; j < this.ensembleCourses.size(); j++) {
                if(i == j)
                    continue;

                Run r = this.ensembleCourses.get(i);
                Run r2 = this.ensembleCourses.get(j);

                if(r.equals(r2))
                    return false;
            }
        }

        return true;
    }

    /* ===================================================================== */
    /*       PARTIE 1 : ITERATEUR POUR TOUTES LES RUNS (Iterable<Run>)       */
    /* ===================================================================== */

    /**
     * @effects Retourne un itérateur parcourant toutes les courses dans l'ordre d'insertion.
     * @return Un objet Iterator<Run> qui parcourt toutes les courses de ce RunSet.
     *
     * Remarque : Ce premier itérateur (retourné par iterator()) peut utiliser directement
     *           l'itérateur Java de ensembleCourses (ArrayList) pour respecter l'ordre et
     *           renvoyer chaque Run une seule fois.
     */
    @Override
    public Iterator<Run> iterator() {
        // Nous réutilisons l'itérateur standard de ArrayList, ce qui est permis.
        // Cela permet d'utiliser une boucle for-each (externe) sur un RunSet.
        return this.ensembleCourses.iterator();
    }

    /* ================================================================== */
    /*       PARTIE 2 : ITERATEUR POUR LES RUNS >= 30 MIN PERSONNALISÉ   */
    /* ================================================================== */

    /**
     * @effects Retourne un itérateur personnalisé qui ne produit que les Runs
     *          d'une durée >= 30 minutes, dans l'ordre d'insertion.
     * @return Un objet Iterator<Run> filtrant les Runs < 30 minutes.
     *
     * Remarque : Cet itérateur ne peut pas être utilisé dans une boucle for-each
     *            car nous n'implémentons pas Iterable pour ce filtre. On montre
     *            donc l'usage dans un while ou for classique.
     */
    public Iterator<Run> longRunsIterator() {
        return new Iterator<Run>() {
            private int currentIndex = 0; // position courante

            /**
             * @requires Rien de particulier
             * @effects Avance currentIndex jusqu'à pointer sur une Run >= 30 minutes,
             *          ou jusqu'à la fin de ensembleCourses si aucune n'est plus >= 30.
             */
            private void skipNonLongRuns() {
                while (currentIndex < ensembleCourses.size()
                        && ensembleCourses.get(currentIndex).getDurationInMinutes() < 30.0f) {
                    currentIndex++;
                }
            }

            /**
             * @return true s'il reste au moins une Run >= 30 minutes à parcourir,
             *         false sinon.
             */
            @Override
            public boolean hasNext() {
                skipNonLongRuns();
                return currentIndex < ensembleCourses.size();
            }

            /**
             * @requires hasNext() == true
             * @return la prochaine Run >= 30 minutes dans l'ordre d'insertion
             * @throws NoSuchElementException si hasNext() == false
             */
            @Override
            public Run next() {
                skipNonLongRuns();
                if (!hasNext()) {
                    throw new NoSuchElementException("No more 30+ min runs.");
                }
                // On récupère la Run courante et on avance l'index
                return ensembleCourses.get(currentIndex++);
            }

            /**
             * Supprimer une Run de la collection sous-jacente n'est pas supporté dans cet exemple.
             */
            @Override
            public void remove() {
                throw new UnsupportedOperationException("Removal not supported.");
            }
        };
    }
}
