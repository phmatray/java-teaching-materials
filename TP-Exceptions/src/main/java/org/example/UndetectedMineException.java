package org.example;

/**
 * UndetectedMineException est une exception non vérifiée signalant la détection d'une mine non identifiée.
 *
 * @overview Représente le cas inattendu où une mine non détectée est rencontrée lors de la traversée.
 */
class UndetectedMineException extends RuntimeException {

    /**
     * Construit une nouvelle UndetectedMineException avec le message spécifié.
     *
     * @param message Le message décrivant la mine non détectée.
     */
    public UndetectedMineException(String message) {
        super(message);
    }
}
