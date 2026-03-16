/**
 * @overview Un Run représente l'enregistrement d'une course à pieds.
 * Les Run sont immutables.
 * @specfield date (String) - Date de la course (format: yyyy-mm-dd)
 * @specfield momentDebut (String) - Heure de départ de la course (format: yyyy-mm-dd)
 * @specfield duréeMins (Float) - Durée (en minutes) de la course
 * @invariant date est formatée comme suit: yyyy-mm-dd
 * @invariant momentDebut est formaté comme suit: hh:mm:ss
 * @invariant duréeMins > 0
 */
public class Run {
    private String date;
    private String startTime;
    private float durationMinutes;
    /**
     * FA(c) = < c.date,  c.startTime, c.durationMinutes >
     *
     * IR(c) = c.date != null &&
     *         c.date est formatée comme suit: yyyy-mm-dd &&
     *         startTime != null &&
     *         startTime est formaté comme suit: hh:mm:ss &&
     *         durationMinutes > 0
     */

    /**
     * @throws NegativeDurationException si durationMinutes <= 0
     * @requires date != null &&
     * startTime != null &&
     * date est formatée comme suit: yyyy-mm-dd &&
     * startTime est formaté comme suit: hh:mm:ss
     * @effects Sinon, crée un nouveau Run r tel que:
     * r.date = date &&
     * r.momentDebut = startTime &&
     * r.duréeMins = durationMinutes
     */
    public Run(String date, String startTime, float durationMinutes) throws NegativeDurationException {
        if (durationMinutes <= 0)
            throw new NegativeDurationException("Run.Run(String, String, float)");

        this.date = date;
        this.startTime = startTime;
        this.durationMinutes = durationMinutes;
    }

    /**
     * @requires original != null
     * @effects Crée un nouveau Run r qui est une shallow copy de orignal, tel que:
     * r.date = original.date &&
     * r.momentDebut = original.momentDebut
     * r.duréeMins = original.duréeMins
     */
    public Run(Run original) {
        this.date = original.date;
        this.startTime = original.startTime;
        this.durationMinutes = original.durationMinutes;
    }

    /**
     * @return this.date
     */
    public String getDate() {
        return this.date;
    }

    /**
     * @return this.momentDebut
     */
    public String getStartTime() {
        return this.startTime;
    }

    /**
     * @return this.duréeMins
     */
    public float getDurationInMinutes() {
        return this.durationMinutes;
    }

    /**
     * @return Un nouveau Run r tel que
     * r.date = newDate &&
     * r.momentDebut = this.momentDebut &&
     * r.duréeMins = this.duréeMins
     * @requires newDate != null &&
     * newDate est formatée comme suit: yyyy-mm-dd
     */
    public Run setDate(String newDate) {
        Run newCopy = new Run(this);
        newCopy.date = newDate;

        return newCopy;
    }

    /**
     * @return Un nouveau Run r tel que
     * r.date = this.date &&
     * r.momentDebut = newStartTime &&
     * r.duréeMins = this.duréeMins
     * @requires newStartTime != null &&
     * newStartTime est formaté comme suit: hh:mm:ss
     */
    public Run setStartTime(String newStartTime) {
        Run newCopy = new Run(this);
        newCopy.startTime = newStartTime;

        return newCopy;
    }

    /**
     * @return Sinon, retourne un nouveau Run r tel que
     * r.date = this.date &&
     * r.momentDebut = this.momentDebut &&
     * r.duréeMins = newDurationMinutes
     * @throws NegativeDurationException si newDurationMinutes <= 0
     */
    public Run setDurationInMinutes(float newDurationMinutes) {
        if (newDurationMinutes <= 0)
            throw new NegativeDurationException("Run.setDurationInMinutes()");

        Run newCopy = new Run(this);
        newCopy.durationMinutes = newDurationMinutes;

        return newCopy;
    }

    @Override
    public int hashCode() {
        int hash = 17;
        hash = hash + 31 * this.date.hashCode();
        hash = hash + 31 * this.startTime.hashCode();
        hash = hash + 31 * new Float(this.durationMinutes).hashCode();

        return hash;
    }

    public boolean equals(Run run) {
        if (!run.getDate().equals(this.getDate()))
            return false;

        if (!run.getStartTime().equals(this.getStartTime()))
            return false;

        if (run.getDurationInMinutes() != this.getDurationInMinutes())
            return false;

        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null)
            return false;

        if (!(o instanceof Run))
            return false;

        return this.equals((Run) o);
    }

    public String toString() {
        return "Run { date: " + this.date + ", startTime: " + this.startTime + ", duration: " + this.durationMinutes + " mins }";
    }

    //NOTE_ETUDIANTS: pour une question de simplicité, on ne vérifie pas ici le format de la date et du moment de début de la course
    public boolean repOk() {
        if (this.date == null)
            return false;

        if (this.startTime == null)
            return false;

        if (this.durationMinutes <= 0)
            return false;

        return true;
    }
}
