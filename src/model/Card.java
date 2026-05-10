package model;

/**
 * Description: Card class represents a Pokemon trading card with its
 * properties.
 * Stores information about a card such as name, type, rarity, expansion set,
 * ID, and price.
 */
public abstract class Card extends Collectable implements Priceable {

    // Attributes

    private String expansion;
    private double price;

    // Methods

    /**
     * Description: Constructs a Card object with the specified properties.
     *
     * @param name      The name of the card
     * @param rarity    The rarity level of the card
     * @param expansion The expansion set the card belongs to
     * @param id        The unique identification number of the card
     * @param price     The price of the card
     */
    public Card(String name, Rarity rarity, String expansion, String id, double price) {
        super(name, id, rarity);
        this.expansion = expansion;
        this.price = price;

    }

    /**
     * Description: Returns the expansion set of the card.
     * 
     * @return a String containing the card's expansion set
     */
    public String getExpansion() {
        return expansion;
    }

    /**
     * Description: Sets the expansion set of the card.
     * 
     * @param expansion the new expansion set to assign to the card
     */
    public void setExpansion(String expansion) {
        this.expansion = expansion;
    }

    /**
     * Description: Returns the price of the card.
     * 
     * @return a double containing the card's price
     */
    @Override
    public double getPrice() {
        return price;
    }

    /**
     * Description: Sets the price of the card.
     * 
     * @param price the new price to assign to the card
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Description: Returns a string representation of the card with all its
     * information.
     *
     * @return A formatted string containing the card's name, type, rarity,
     *         expansion, ID, and price
     */
    @Override
    public String toString() {

        return super.toString() +
                "\nExpansion: " + expansion +
                "\nPrice: " + price;

    }

}
