package model;

/**
 * Represents a collectible coin in the system.
 * A coin extends Accesory and adds specific attributes such as
 * heads design, tails design, and diameter measurements.
 * 
 */
public class Coin extends Accesory {

    /**
     * The design or image on the heads side of the coin.
     */
    private String heads;

    /**
     * The design or image on the tails side of the coin.
     */
    private String tails;

    /**
     * The diameter of the coin in millimeters.
     */
    private double diameter;

    /**
     * Constructs a new coin with the specified parameters.
     * 
     * @param name The name of the coin
     * @param id The unique identifier of the coin
     * @param rarity The rarity level of the coin
     * @param lauchYear The launch year of the coin
     * @param conservationStatus The conservation status of the coin
     * @param heads The design on the heads side
     * @param tails The design on the tails side
     * @param diameter The diameter of the coin in millimeters
     */
    public Coin(String name, String id, Rarity rarity, int lauchYear, ConservationStatus conservationStatus,
            String heads, String tails, double diameter) {
        super(name, id, rarity, lauchYear, conservationStatus);
        this.heads = heads;
        this.tails = tails;
        this.diameter = diameter;
    }

    /**
     * Gets the design on the heads side of the coin.
     * 
     * @return The heads design
     */
    public String getHeads() {
        return heads;
    }

    /**
     * Sets the design on the heads side of the coin.
     * 
     * @param heads The heads design to set
     */
    public void setHeads(String heads) {
        this.heads = heads;
    }

    /**
     * Gets the design on the tails side of the coin.
     * 
     * @return The tails design
     */
    public String getTails() {
        return tails;
    }

    /**
     * Sets the design on the tails side of the coin.
     * 
     * @param tails The tails design to set
     */
    public void setTails(String tails) {
        this.tails = tails;
    }

    /**
     * Gets the diameter of the coin.
     * 
     * @return The diameter in millimeters
     */
    public double getDiameter() {
        return diameter;
    }

    /**
     * Sets the diameter of the coin.
     * 
     * @param diameter The diameter in millimeters to set
     */
    public void setDiameter(double diameter) {
        this.diameter = diameter;
    }

    /**
     * Returns a string representation of the Coin with all its information.
     * 
     * @return A formatted string containing the coin's information including
     *         name, ID, rarity, launch year, conservation status, heads, tails, and diameter
     */
    @Override
    public String toString() {

        return super.toString() +
                "\nCara: " + heads +
                "\nSello: " + tails +
                "\nDiametro: " + diameter;

    }

}
