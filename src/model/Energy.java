package model;

/**
 * Description: Represents an Energy card in the Pokedex.
 * 
 * Energy cards are a specialized type of card that extend the base Card class
 * with energy-specific attributes such as level and type. These cards are used
 * in Pokemon Trading Card Game mechanics.
 */
public class Energy extends Card {

    private int level;
    private Type type;

    /**
     * Constructs an Energy card with the specified attributes.
     * 
     * Initializes a new Energy card with all required properties including inherited
     * Card attributes and Energy-specific attributes.
     * 
     * Preconditions:
     * - All parameters must not be null except level which must be a valid integer.
     * - The id parameter must be unique within the Pokedex.
     * - The price must be a non-negative value.
     * - The level must be a valid energy level.
     * - The type must be a valid Type enum value.
     * 
     * @param name the name of the Energy card.
     * @param rarity the rarity level of the card (must be a valid Rarity enum value).
     * @param expansion the expansion set the card belongs to.
     * @param id the unique identifier for the card.
     * @param price the price of the card.
     * @param level the energy level of the card.
     * @param type the type of energy (must be a valid Type enum value).
     */
    public Energy(String name, Rarity rarity, String expansion, String id, double price, int level, Type type) {
        super(name, rarity, expansion, id, price);
        this.level = level;
        this.type = type;
    }

     /**
     * Retrieves the energy level of the card.
     * 
     * @return the energy level as an integer.
     */
    public int getLevel() {
        return level;
    }

     /**
     * Sets the energy level of the card.
     * 
     * @param level the new energy level to set.
     */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Retrieves the energy type of the card.
     * 
     * @return the Type enum value representing the energy type.
     */
    public Type getType() {
        return type;
    }

    /**
     * Sets the energy type of the card.
     * 
     * @param type the new Type enum value to set.
     */
    public void setType(Type type) {
        this.type = type;
    }

     /**
     * Returns a string representation of the Energy card.
     * 
     * Provides a formatted string containing all card information inherited from
     * the parent Card class plus Energy-specific attributes (level and type).
     * 
     * @return a string representation of the Energy card including all attributes.
     */
    @Override
    public String toString() {
        return super.toString() + "\nLevel: " + level
                + "\nType: " + type;

    }

}
