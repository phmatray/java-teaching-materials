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
   *         pour tout i, j tels que: 0 <= i < j < c.ensembleCourses.size(), c.ensembleCourses.get(i).equals(c.ensembleCourses.get(j)) == false (i.e. pas de doublons)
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

  /**
   * @overview Va utiliser un itérateur interne à Java pour parcourir this, notamment via une boucle du type forEach
   * @return un générateur qui produira tous les éléments de this
   * @requires this ne doit pas être modifié pendant que le générateur est utilisé
   */  
  @Override
  public Iterator<Run> iterator() {
    return Collections.unmodifiableCollection(ensembleCourses).iterator();
  }


  /**
   * @overview Va utiliser un itérateur personnalisé pour pouvoir appliquer des règles spécifique lors du parcours de this
   * @return un générateur qui produira la liste des Run de plus de 30 minutes contenues dans this, chacun exactement une seule fois
   * @requires this ne doit pas être modifié pendant que le générateur est utilisé
   */  
  public Iterator<Run> runsEqualOrOver30() {
    return new RunEqualOrOver30Gen();
  }

  private class RunEqualOrOver30Gen implements Iterator<Run> {
      private int n;
      private Run nextRun = null;
      
      /**
       * @modifies n
       */        
      RunEqualOrOver30Gen() { 
        if (ensembleCourses.get(0) == null){
          n = 1;
        } else {
          n = 0;
          FindNext();
        }
      }


      /**
       * @modifies n, nextRun       
       */
      private void FindNext() {
        for(int e=n; e < ensembleCourses.size(); e++) {
          n = e+1;
          if(ensembleCourses.get(e) != null && (ensembleCourses.get(e).getDurationInMinutes() >= 30.0f)) {
            nextRun = ensembleCourses.get(e);
            return;
          }
        }
        nextRun = null;
      }
      
      /**
       * @return true s'il y a encore une Run correspondant au critère du générateur présente dans this, false sinon
       * 
       */         
      @Override
      public boolean hasNext() { 
        return nextRun != null;
      }
      
      /**
       * @requires hasNext() == true
       * @modifies cet itérateur (position courante avancée)* 
       * @return la prochaine Run répondant au critère du générateur et présente dans this
       * @throws NoSuchElementException lorsqu'aucune Run correspondant au critère du générateur n'est présente dans this        
       */
      @Override
      public Run next() throws NoSuchElementException
      {
        if (!hasNext()) {
          throw new NoSuchElementException("RunSet.RunEqualOrOver30Gen.next()");
        }
        Run run = nextRun;
        FindNext();
        return run;        
      }

  }

}
