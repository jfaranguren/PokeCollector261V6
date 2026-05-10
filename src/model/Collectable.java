package model;

/**
 * Description: Collectable class represents a Collectable with its properties.
 * Stores information such as name and ID.
 */
public abstract class Collectable {

    // Attributes
    private String id;
    private String name;
    private Rarity rarity;

    // Methods
    /**
     * Description: Constructs a Collectable object with the specified properties.
     *
     * @param name   The name of the Collectable
     * @param id     The unique identification number of the Collectable
     * @param rarity The Rarity of the Collectable
     */
    public Collectable(String name, String id, Rarity rarity) {
        this.name = name;
        this.id = id;
        this.rarity = rarity;
    }

    /**
     * Description: Returns the unique identification number of the Collectable.
     * 
     * @return a String containing the Collectable's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Description: Sets the name of the Collectable.
     * 
     * @param name the new name to assign to the Collectable
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Description: Returns the name of the Collectable.
     * 
     * @return a String containing the Collectable's name
     */
    public String getName() {
        return name;
    }

    /**
     * Description: Returns the rarity level of the Collectable.
     * 
     * @return a Rarity containing the Collectable's rarity level
     */
    public Rarity getRarity() {
        return rarity;
    }

    /**
     * Description: Sets the rarity level of the Collectable.
     * 
     * @param rarity the new rarity level to assign to the Collectable
     */
    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
    }

    /**
     * Description: Returns a string representation of the collectable with all its
     * information.
     *
     * @return A formatted string containing the collectable's name and ID
     */
    @Override
    public String toString() {

        return "Nombre: " + name +
                "\nID: " + id +
                "\nRareza: " + rarity;

    }

}
