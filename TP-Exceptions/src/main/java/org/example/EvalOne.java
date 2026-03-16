package org.example;

/**
 * @overview Ce programme simule la traversée d’un terrain miné à l’aide d’exceptions pour modéliser
 *           la détection de mines de types différents. La méthode principale effectue plusieurs tentatives
 *           de traversée (via traverser()), laquelle appelle 10 fois deminer(). La méthode deminer()
 *           invoque à son tour creuser(), qui génère une valeur aléatoire et lève l'exception correspondante :
 *           > ExplosiveMineException pour une mine explosive (exception vérifiée),
 *           > IncendiaryMineException pour une mine incendiaire (exception vérifiée),
 *           > UndetectedMineException pour une mine non détectée (exception non vérifiée).
 */
public class EvalOne {

    /**
     * Point d'entrée du programme.
     *
     * @param args Les arguments de la ligne de commande (non utilisés).
     * @effects Affiche sur la console le nombre de tentatives nécessaires pour traverser le terrain miné.
     */
    public static void main(String[] args) {
        int compteur = 0;
        // Tant que la traversée échoue (retourne false), on recommence
        while (!traverser()) {
            compteur++;
        }
        // On incrémente la dernière tentative réussie
        compteur++;
        System.out.println(compteur + " tentative(s) a(ont) été nécessaire(s) pour traverser !");
    }

    /**
     * Tente de neutraliser une mine en appelant la méthode creuser().
     *
     * @effects Affiche sur la console l’information correspondant au résultat :
     *          > Affiche "Aucune mine n'a été trouvée." si aucune exception n'est levée,
     *          > Affiche "Neutralisation d'une mine explosive." ou "Neutralisation d'une mine incendiaire."
     *            en cas d’exception vérifiée.
     *          Si creuser() lève une UndetectedMineException, celle-ci est propagée.
     */
    public static void deminer() {
        try {
            // La méthode creuser() peut lancer une exception
            creuser();
            System.out.println("Aucune mine n'a été trouvée.");
        } catch (ExplosiveMineException e) {
            System.out.println("Neutralisation d'une mine explosive.");
        } catch (IncendiaryMineException e) {
            System.out.println("Neutralisation d'une mine incendiaire.");
        }
        // En cas d'UndetectedMineException, celle-ci n'est pas attrapée ici et remontera dans traverser()
    }

    /**
     * Génère une valeur aléatoire et lève l'exception correspondant à la mine détectée.
     *
     * @effects Lève :
     *          > une ExplosiveMineException si la valeur générée est entre 1 et 3,
     *          > une IncendiaryMineException si la valeur générée est entre 4 et 7,
     *          > une UndetectedMineException si la valeur générée est entre 8 et 10.
     * @throws ExplosiveMineException si la valeur est comprise entre 1 et 3.
     * @throws IncendiaryMineException si la valeur est comprise entre 4 et 7.
     * (UndetectedMineException est non vérifiée, donc sa déclaration n'est pas obligatoire)
     */
    public static void creuser() throws ExplosiveMineException, IncendiaryMineException {
        int value = (int) (Math.random() * 10) + 1; // valeur entre 1 et 10
        // Selon la valeur, on lance l'exception correspondante
        if (value >= 1 && value <= 3) {
            throw new ExplosiveMineException("Mine explosive détectée !");
        } else if (value >= 4 && value <= 7) {
            throw new IncendiaryMineException("Mine incendiaire détectée !");
        } else if (value >= 8 && value <= 10) {
            throw new UndetectedMineException("Mine non détectée !");
        }
    }

    /**
     * Effectue une tentative de traversée du terrain miné en appelant 10 fois la méthode deminer().
     *
     * @effects Affiche "Tentative de traversée..." sur la console. Si l’un des appels à deminer()
     *          lève une UndetectedMineException, affiche "Boum !" et retourne false ; sinon, retourne true.
     * @return true si la traversée se déroule sans interruption par une UndetectedMineException, false sinon.
     */
    public static boolean traverser() {
        System.out.println("Tentative de traversée...");
        for (int i = 0; i < 10; i++) {
            try {
                deminer();
            } catch (UndetectedMineException e) {
                // Exception non vérifiée non neutralisée : affichage du message et échec de la traversée
                System.out.println("Boum !");
                return false;
            }
        }
        return true;
    }

    /*
     Selon la norme Java, les exceptions vérifiées et les exceptions non vérifiées sont
     traitées différemment en termes de spécification et de gestion des exceptions.
     En supposant qu'un de vos collègues ait suivi la norme Java pour la spécification
     et la gestion des exceptions non vérifiées, voici les différences principales
     que l'on pourrait constater dans son code et ses spécifications par rapport
     aux vôtres (qui respectent les bonnes pratiques vues dans le cours) :

     - 1ère différence :
       Les exceptions vérifiées (ExplosiveMineException et IncendiaryMineException) doivent
       être déclarées dans la signature des méthodes (via le mot-clé throws) et obligent
       l'appelant à les gérer explicitement (par try-catch ou par propagation).
       En revanche, les exceptions non vérifiées (UndetectedMineException) n'ont pas besoin
       d'être déclarées dans la signature des méthodes, ce qui allège le contrat de la méthode.

     - 2ème différence :
       Dans la documentation et les spécifications, les exceptions vérifiées font partie
       intégrante du contrat de la méthode et doivent être clairement indiquées avec
       l'annotation @throws. Cela permet à l'appelant de savoir quels cas d'erreur il doit gérer.
       Les exceptions non vérifiées, quant à elles, reposent sur une gestion implicite.
       Même s'il est recommandé de les documenter pour clarifier le comportement de la méthode,
       elles ne sont pas obligatoirement spécifiées dans la signature, ce qui permet une
       propagation plus "silencieuse" lors de l'exécution.

     - 3ème différence (ajoutée pour plus de précision) :
       Les exceptions vérifiées sont généralement utilisées pour signaler des conditions
       d'erreur récupérables, permettant ainsi à l'appelant de mettre en place des stratégies
       de récupération. En revanche, les exceptions non vérifiées indiquent souvent des
       erreurs de programmation ou des situations irrécupérables (par exemple, violation
       d'invariants ou d'états incohérents), et leur gestion explicite n'est pas requise,
       ce qui simplifie la signature des méthodes.
    */
}