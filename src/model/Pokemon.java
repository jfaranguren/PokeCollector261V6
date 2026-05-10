package model;

/**
 * Description: Represents a Pokemon card in the Pokedex.
 * 
 * Pokemon cards are a specialized type of card that extend the base Card class
 * with Pokemon-specific attributes such as type. These cards are used in
 * Pokemon
 * Trading Card Game mechanics and represent individual Pokemon creatures.
 */
public class Pokemon extends Card {

    private Type type;

    /**
     * Constructs a Pokemon card with the specified attributes.
     * 
     * Initializes a new Pokemon card with all required properties including
     * inherited
     * Card attributes and Pokemon-specific attributes.
     * 
     * Preconditions:
     * - All parameters must not be null.
     * - The id parameter must be unique within the Pokedex.
     * - The price must be a non-negative value.
     * - The type must be a valid Type enum value.
     * 
     * Postconditions:
     * - A new Pokemon card object is created with all attributes initialized.
     * 
     * @param name      the name of the Pokemon card.
     * @param rarity    the rarity level of the card (must be a valid Rarity enum
     *                  value).
     * @param expansion the expansion set the card belongs to.
     * @param id        the unique identifier for the card.
     * @param price     the price of the card.
     * @param type      the type of Pokemon (must be a valid Type enum value).
     */
    public Pokemon(String name, Rarity rarity, String expansion, String id, double price, Type type) {
        super(name, rarity, expansion, id, price);
        this.type = type;
    }

    /**
     * Description: Returns the type of the card.
     * 
     * @return a Type containing the card's type (e.g., Fire, Water, Grass)
     */
    public Type getType() {
        return type;
    }

    /**
     * Description: Sets the type of the card.
     * 
     * @param type the new type to assign to the card
     */
    public void setType(Type type) {
        this.type = type;
    }

    /**
     * Returns a string representation of the Pokemon card.
     * 
     * Provides a formatted string containing all card information inherited from
     * the parent Card class plus Pokemon-specific attributes (type).
     * 
     * @return a string representation of the Pokemon card including all attributes.
     */
    @Override
    public String toString() {
        return super.toString() + "\nType: " + type;

    }

}
