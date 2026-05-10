package model;

/**
 * Represents a collectible die (dice) in the system.
 * A die extends Accesory and implements Priceable.
 * It contains attributes for the number of sides and special symbols,
 * and can have a calculated price based on these properties.
 * 
 */
public class Die extends Accesory implements Priceable {

    /**
     * The number of sides on the die.
     */
    private int sides;

    /**
     * The number of special symbols on the die.
     */
    private int specialSimbols;

    /**
     * Constructs a new die with the specified parameters.
     * 
     * @param name The name of the die
     * @param id The unique identifier of the die
     * @param rarity The rarity level of the die
     * @param lauchYear The launch year of the die
     * @param conservationStatus The conservation status of the die
     * @param sides The number of sides on the die
     * @param specialSimbols The number of special symbols on the die
     */
    public Die(String name, String id, Rarity rarity, int lauchYear, ConservationStatus conservationStatus, int sides,
            int specialSimbols) {
        super(name, id, rarity, lauchYear, conservationStatus);
        this.sides = sides;
        this.specialSimbols = specialSimbols;
    }

    /**
     * Gets the number of sides on the die.
     * 
     * @return The number of sides
     */
    public int getSides() {
        return sides;
    }

    /**
     * Sets the number of sides on the die.
     * 
     * @param sides The number of sides to set
     */
    public void setSides(int sides) {
        this.sides = sides;
    }

    /**
     * Gets the number of special symbols on the die.
     * 
     * @return The number of special symbols
     */
    public int getSpecialSimbols() {
        return specialSimbols;
    }

    /**
     * Sets the number of special symbols on the die.
     * 
     * @param specialSimbols The number of special symbols to set
     */
    public void setSpecialSimbols(int specialSimbols) {
        this.specialSimbols = specialSimbols;
    }

    /**
     * Calculates and returns the price of the die.
     * The price is calculated as the product of the number of sides and special symbols.
     * 
     * @return The calculated price as the product of sides and specialSimbols
     */
    @Override
    public double getPrice() {
        return sides * specialSimbols;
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
                "\nLados: " + sides +
                "\nSimbolos especiales: " + specialSimbols +
                "\nPrecio: " + getPrice();

    }

}
