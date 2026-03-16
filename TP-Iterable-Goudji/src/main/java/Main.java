import java.util.Iterator;

public class Main {

      /**
       * @modifies System.out
       * @effects Crée 4 Runs et les ajoute à un RunSet, 
       * affiche dans la console la représentation textuelle de tous les Run présents dans la collection en s'appuyant sur l'implémentation de Iterable<Run> dans la classe RunSet 
       * et finit par afficher dans la console les Runs de durée supérieure ou égale à 30 minutes grâce à l'appel d'une procédure retournant 
       * un Iterator<Run> du type de l'inner class RunEqualOrOver30Gen contenue dans RunSet
       */    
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
        for (Run run : set) {
            System.out.println(run.toString());
        }

        System.out.println("=====Liste des Runs de 30 minutes ou plus=====");
        try {
            Iterator<Run> runs = set.runsEqualOrOver30();
            while (runs.hasNext()) {            
                System.out.println(runs.next().toString());
            }

        } catch (Exception e) {
            System.out.println(e.toString());
        } 
    }
}
