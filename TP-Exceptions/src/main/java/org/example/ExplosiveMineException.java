package org.example;

/**
 * ExplosiveMineException est une exception vérifiée signalant la détection d'une mine explosive.
 *
 * @overview Représente le cas où une mine explosive est détectée lors de la traversée.
 */
class ExplosiveMineException extends Exception {

    /**
     * Construit une nouvelle ExplosiveMineException avec le message spécifié.
     *
     * @param message Le message décrivant la mine explosive détectée.
     */
    public ExplosiveMineException(String message) {
        super(message);
    }
}