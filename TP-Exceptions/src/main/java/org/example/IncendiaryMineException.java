package org.example;

/**
 * IncendiaryMineException est une exception vérifiée signalant la détection d'une mine incendiaire.
 *
 * @overview Représente le cas où une mine incendiaire est détectée lors de la traversée.
 */
class IncendiaryMineException extends Exception {

    /**
     * Construit une nouvelle IncendiaryMineException avec le message spécifié.
     *
     * @param message Le message décrivant la mine incendiaire détectée.
     */
    public IncendiaryMineException(String message) {
        super(message);
    }
}
