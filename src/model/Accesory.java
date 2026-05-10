package model;

/**
 * Abstract class that represents a collectable accessory in the system.
 * An accessory extends Collectable and adds information about
 * the launch year and conservation status.
 * 
 */
public abstract class Accesory extends Collectable {

    /**
     * The launch year of the accessory.
     */
    private int lauchYear;

    /**
     * The current conservation status of the accessory.
     */
    private ConservationStatus conservationStatus;

    /**
     * Constructs a new accessory with the specified parameters.
     * 
     * @param name The name of the accessory
     * @param id The unique identifier of the accessory
     * @param rarity The rarity level of the accessory
     * @param lauchYear The launch year of the accessory
     * @param conservationStatus The conservation status of the accessory
     */
    public Accesory(String name, String id, Rarity rarity, int lauchYear, ConservationStatus conservationStatus) {
        super(name, id, rarity);
        this.lauchYear = lauchYear;
        this.conservationStatus = conservationStatus;
    }

    /**
     * Gets the launch year of the accessory.
     * 
     * @return The launch year of the accessory
     */
    public int getLauchYear() {
        return lauchYear;
    }

    /**
     * Sets the launch year of the accessory.
     * 
     * @param lauchYear The launch year to set
     */
    public void setLauchYear(int lauchYear) {
        this.lauchYear = lauchYear;
    }

    /**
     * Gets the current conservation status of the accessory.
     * 
     * @return The conservation status of the accessory
     */
    public ConservationStatus getConservationStatus() {
        return conservationStatus;
    }

    /**
     * Sets the conservation status of the accessory.
     * 
     * @param conservationStatus The conservation status to set
     */
    public void setConservationStatus(ConservationStatus conservationStatus) {
        this.conservationStatus = conservationStatus;
    }

    /**
     * Description: Returns a string representation of the accesory with all its
     * information.
     *
     * @return A formatted string containing the accesory's name, ID, rarity,
     *         lauchYear and conservationStatus
     * 
     */
    @Override
    public String toString() {

        return super.toString() +
                "\nAnno lanzamiento: " + lauchYear +
                "\nEstado de conservacion: " + conservationStatus;

    }

}
