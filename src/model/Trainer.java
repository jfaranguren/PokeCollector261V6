package model;

/**
 * Represents a Trainer card in the Pokedex.
 * 
 * Trainer cards are a specialized type of card that extend the base Card class
 * with Trainer-specific attributes such as skill and role. These cards are used
 * in Pokemon Trading Card Game mechanics to support gameplay with various abilities
 * and strategic functions.
 * 
 */
public class Trainer extends Card{

    private String skill;
    private Role role;
    
    /**
     * Constructs a Trainer card with the specified attributes.
     * 
     * Initializes a new Trainer card with all required properties including inherited
     * Card attributes and Trainer-specific attributes.
     * 
     * Preconditions:
     * - All parameters must not be null.
     * - The id parameter must be unique within the Pokedex.
     * - The price must be a non-negative value.
     * - The role must be a valid Role enum value.
     * 
     * Postconditions:
     * - A new Trainer card object is created with all attributes initialized.
     * 
     * @param name the name of the Trainer card.
     * @param rarity the rarity level of the card (must be a valid Rarity enum value).
     * @param expansion the expansion set the card belongs to.
     * @param id the unique identifier for the card.
     * @param price the price of the card.
     * @param skill the skill or ability provided by the Trainer card.
     * @param role the role of the Trainer (must be a valid Role enum value).
     */
    public Trainer(String name, Rarity rarity, String expansion, String id, double price, String skill, Role role) {
        super(name, rarity, expansion, id, price);
        this.skill = skill;
        this.role = role;
    }

    /**
     * Retrieves the skill or ability of the Trainer card.
     * 
     * @return the skill as a string.
     */
    public String getSkill() {
        return skill;
    }

    /**
     * Sets the skill or ability of the Trainer card.
     * 
     * @param skill the new skill to assign to the card.
     */
    public void setSkill(String skill) {
        this.skill = skill;
    }

    /**
     * Retrieves the role of the Trainer card.
     * 
     * @return the Role enum value representing the Trainer's role.
     */
    public Role getRole() {
        return role;
    }

     /**
     * Sets the role of the Trainer card.
     * 
     * @param role the new Role enum value to assign to the card.
     */
    public void setRole(Role role) {
        this.role = role;
    }

    /**
     * Returns a string representation of the Trainer card.
     * 
     * Provides a formatted string containing all card information inherited from
     * the parent Card class plus Trainer-specific attributes (skill and role).
     * 
     * @return a string representation of the Trainer card including all attributes.
     */
    @Override
    public String toString() {
        return super.toString() + "\nSkill: " + skill
         + "\nRole: " + role;

    }

    
    
    
}
