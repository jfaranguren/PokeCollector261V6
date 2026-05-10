package model;

import java.util.ArrayList;

/**
 * Description: The Controller class manages a collection of Pokémon cards
 * (Pokedex). It provides functionalities to add, manage, and retrieve cards
 * in the collection.
 */
public class Controller {

    /**
     * ArrayList that stores all the Pokémon cards in the collection.
     */
    private ArrayList<Collectable> collection;

    /**
     * MatrixHandler instance used to generate and manipulate matrix representations
     * and operations
     */
    private MatrixHandler matrixHandler;

    /**
     * Description: Initializes a new Controller with an empty Pokedex ArrayList.
     * Also loads test data into the Pokedex.
     * 
     * Postcondition: The pokedex ArrayList is initialized and populated with test
     * data.
     */
    public Controller() {
        collection = new ArrayList<Collectable>();
        matrixHandler = new MatrixHandler();
        loadTestData();

    }

    /**
     * Description: Loads test data into the Pokedex for demonstration purposes.
     * Registers three test cards with predefined information.
     * 
     * Precondition: The pokedex ArrayList must be initialized.
     * Postcondition: Three test cards are added (if possible) to the Pokedex.
     */
    public void loadTestData() {

        // Registro de Trainer
        registerCard("Red's Challenge", "EPIC", "Aura", 100,
                "You can play this card only if you discard 2 other cards from your hand. Search your deck for a card and put it into your hand. Then, shuffle your deck",
                "SUPPORTER");

        // Registros de Pokemon
        registerCard("Pikachu", "NORMAL", "Rocky Ridges", 2.0, "ELECTRIC");
        registerCard("Raichu", "NORMAL", "Rocky Ridges", 4.0, "ELECTRIC");
        registerCard("Blastoise", "RARE", "Void Dimension", 14.0, "WATER");

        // Registro de Energy
        registerCard("Fire", "NORMAL", "Aura", 0.5, 1, "FIRE");

        // Registro de Die (Pendiente metodo registerAccesory(...))
        collection.add(new Die("Dado Base", "0", Rarity.NORMAL, 2020, ConservationStatus.GOOD, 6, 2));

        // Registro de Coin (Pendiente metodo registerAccesory(...))
        collection.add(
                new Coin("Moneda Base", "1", Rarity.NORMAL, 2020, ConservationStatus.GOOD, "Pokebola", "Pikachu", 2.5));
    }

    /**
     * Description: Registers a new Pokémon card in the Pokedex.
     * Creates a Card object with the provided details and adds it to the first
     * available
     * Precondition: The pokedex ArrayList must be initialized.
     * Postcondition: If available null position is found, a new Card object is
     * added
     * to to the pokedex.
     * 
     * @param name      the name of the Pokémon card
     * @param rarity    the rarity level of the card
     * @param expansion the expansion set the card belongs to
     * @param price     the price of the card
     * @param type      the type of the Pokémon (e.g., Fire, Water, Grass)
     * @return true if the card is successfully registered, false if the Pokedex is
     *         full
     */
    public boolean registerCard(String name, String rarity, String expansion, double price, String type) {

        if (checkType(type) && checkRarity(rarity)) {

            String id = matrixHandler.generateID(Rarity.valueOf(rarity));

            if (checkCollectableId(id)) {
                Type myType = Type.valueOf(type);

                Rarity myRarity = Rarity.valueOf(rarity);

                Card myCard = new Pokemon(name, myRarity, expansion, id, price, myType);
                return collection.add(myCard);
            }

        }

        return false;

    }

    /**
     * Registers a new Energy card in the Pokedex.
     * 
     * Creates and adds a new Energy card to the Pokedex with the specified
     * attributes.
     * Validates that the card type and rarity are valid before registration.
     * Generates a unique card ID based on the rarity and ensures the ID is not
     * already in
     * use.
     * 
     * Preconditions:
     * - The `matrixHandler` must be initialized and functional.
     * - The `pokedex` collection must be initialized.
     * - The `type` parameter must be a valid value from the Type enum.
     * - The `rarity` parameter must be a valid value from the Rarity enum.
     * 
     * Postconditions:
     * - A new Energy card is added to the Pokedex if all validations pass.
     * 
     * @param name      the name of the Energy card.
     * @param rarity    the rarity level of the card (must be a valid Rarity enum
     *                  value).
     * @param expansion the expansion set the card belongs to.
     * @param price     the price of the card.
     * @param level     the energy level of the card.
     * @param type      the type of energy (must be a valid Type enum value).
     * @return true if the card is successfully registered, false if validation
     *         fails or the card ID is not unique.
     */

    public boolean registerCard(String name, String rarity, String expansion, double price, int level, String type) {

        if (checkType(type) && checkRarity(rarity)) {

            String id = matrixHandler.generateID(Rarity.valueOf(rarity));

            if (checkCollectableId(id)) {
                Type myType = Type.valueOf(type);

                Rarity myRarity = Rarity.valueOf(rarity);

                Card myCard = new Energy(name, myRarity, expansion, id, price, level, myType);
                return collection.add(myCard);
            }

        }

        return false;

    }

    /**
     * Registers a new Trainer card in the Pokedex.
     * 
     * Creates and adds a new Trainer card to the Pokedex with the specified
     * attributes.
     * Validates that the card role and rarity are valid before registration.
     * Generates
     * a unique card ID based on the rarity and ensures the ID is not already in
     * use.
     * 
     * Preconditions:
     * - The `matrixHandler` must be initialized and functional.
     * - The `pokedex` collection must be initialized.
     * - The `role` parameter must be a valid value from the Role enum.
     * - The `rarity` parameter must be a valid value from the Rarity enum.
     * 
     * Postconditions:
     * - A new Trainer card is added to the Pokedex if all validations pass.
     * 
     * @param name      the name of the Trainer card.
     * @param rarity    the rarity level of the card (must be a valid Rarity enum
     *                  value).
     * @param expansion the expansion set the card belongs to.
     * @param price     the price of the card.
     * @param skill     the skill or ability of the Trainer card.
     * @param role      the role of the Trainer card (must be a valid Role enum
     *                  value).
     * @return true if the card is successfully registered, false if validation
     *         fails or
     *         the card ID is not unique.
     */
    public boolean registerCard(String name, String rarity, String expansion, double price, String skill, String role) {

        if (checkRole(role) && checkRarity(rarity)) {

            String id = matrixHandler.generateID(Rarity.valueOf(rarity));

            if (checkCollectableId(id)) {
                Role myRole = Role.valueOf(role);

                Rarity myRarity = Rarity.valueOf(rarity);

                Card myCard = new Trainer(name, myRarity, expansion, id, price, skill, myRole);
                return collection.add(myCard);
            }

        }

        return false;

    }

    /**
     * Description: Checks that the string myType is a valid Type.
     * 
     * @param myType the type of the Pokémon (e.g., Fire, Water, Grass)
     * @return true if myType is a valid Type, false if not.
     */
    public boolean checkType(String myType) {

        Type[] types = Type.values();

        for (Type type : types) {

            if (myType.equals(type.toString())) {
                return true;
            }

        }

        return false;
    }

    /**
     * Description: Checks that the string myRarity is a valid Rarity.
     * 
     * @param myRarity the rarity of the Card (e.g., Normal, Rare)
     * @return true if myRarity is a valid Rarity, false if not.
     */
    public boolean checkRarity(String myRarity) {

        Rarity[] rarities = Rarity.values();

        for (Rarity rarity : rarities) {

            if (myRarity.equals(rarity.toString())) {
                return true;
            }

        }

        return false;
    }

    /**
     * Description: Checks that the string myRole is a valid Role.
     * 
     * @param myRole the rol of the Trainer (e.g., Supporter, Stadium)
     * @return true if myRole is a valid Role, false if not.
     */
    public boolean checkRole(String myRole) {

        Role[] roles = Role.values();

        for (Role role : roles) {

            if (myRole.equals(role.toString())) {
                return true;
            }

        }

        return false;
    }

    /**
     * Description: Checks if a card with the given ID already exists in the
     * Pokedex.
     * Prevents duplicate card IDs from being registered.
     * 
     * Precondition: the pokedex ArrayList must be initialized.
     * 
     * @param id the ID to check for uniqueness
     * @return true if the ID is unique and not in use, false if it already exists
     */
    public boolean checkCollectableId(String id) {

        for (Collectable collectable : collection) {

            if (collectable != null && collectable.getId().equals(id)) {
                return false;
            }

        }

        return true;

    }

    /**
     * Description: Retrieves formatted information about all cards in the Pokedex.
     * Lists each registered card with its position number and name, separated by
     * newlines.
     * Only non-null cards are included in the output.
     * Precondition: the pokedex ArrayList must be initialized.
     * 
     * @return a String containing the formatted list of all cards in the Pokedex,
     *         or an empty string if no cards are registered
     */
    public String getPokedexInformation() {

        String information = "";

        for (int i = 0; i < collection.size(); i++) {
            if (collection.get(i) != null) {
                information += (i + 1) + ". " + collection.get(i).getName() + "\n";
            }

        }

        return information;

    }

    /**
     * Description: Retrieves formatted information about all Pokemon cards in the
     * Pokedex.
     * Lists each registered card with its position number and name, separated by
     * newlines.
     * Only non-null cards are included in the output.
     * Precondition: the pokedex ArrayList must be initialized.
     * 
     * @return a String containing the formatted list of all cards in the Pokedex,
     *         or an empty string if no cards are registered
     */
    public String getPokemonPokedexInformation() {

        String information = "";

        for (int i = 0; i < collection.size(); i++) {
            if (collection.get(i) != null && collection.get(i) instanceof Pokemon) {
                information += (i + 1) + ". " + collection.get(i).getName() + "\n";
            }

        }

        return information;

    }

    /**
     * Description: Retrieves detailed information about a specific card in the
     * Pokedex.
     * Precondition: pokedex ArrayList must be initialized.
     * 
     * @param index the position of the card in the Pokedex ArrayList (0-based
     *              indexing)
     * @return a String containing the card's detailed information, or null if not
     *         implemented
     *         or if the index is out of bounds
     */
    public String getCardInformation(int index) {

        if (checkIndex(index) && collection.get(index) != null) {

            return collection.get(index).toString();

        }

        return null;
    }

    /**
     * Description: Validates if an index is within the valid range of the Pokedex
     * ArrayList.
     * 
     * Precondition: the pokedex ArrayList must be initialized.
     * 
     * @param index the index to validate
     * @return true if the index is within the valid range (0 to MAX_CARDS-1), false
     *         otherwise
     */
    public boolean checkIndex(int index) {

        if (index >= 0 && index < collection.size()) {
            return true;
        }

        return false;
    }

    /**
     * Description: Modifies the information of an existing Pokemon card in the
     * Pokedex.
     * Updates the card's name, type, rarity, expansion, and price.
     * 
     * Precondition: pokedex ArrayList must be initialized.
     * Precondition: index must be valid and within bounds.
     * Postcondition: If the card exists at the given index, its information is
     * updated.
     * 
     * @param index     the position of the card to modify (0-based indexing)
     * @param name      the new name for the card
     * @param type      the new type for the card
     * @param rarity    the new rarity level for the card
     * @param expansion the new expansion set for the card
     * @param price     the new price for the card
     * @return true if the card is successfully modified, false if the index is
     *         invalid or card doesn't exist
     */
    public boolean modifyCard(int index, String name, String type, String rarity, String expansion, double price) {

        if (checkIndex(index) && collection.get(index) != null && collection.get(index) instanceof Pokemon
                && checkType(type)
                && checkRarity(rarity)) {

            Pokemon myPokemon = (Pokemon) collection.get(index);

            myPokemon.setName(name);
            myPokemon.setType(Type.valueOf(type));
            myPokemon.setRarity(Rarity.valueOf(rarity));
            myPokemon.setExpansion(expansion);
            myPokemon.setPrice(price);
            return true;

        }

        return false;
    }

    /**
     * Description: Deletes a card from the Pokedex by setting it to null.
     * The card at the specified index is removed from the collection.
     * 
     * Precondition: the pokedex ArrayList must be initialized.
     * Precondition: index must be valid and within bounds.
     * Postcondition: If a card exists at the given index, it is removed (set to
     * null).
     * 
     * @param index the position of the card to delete (0-based indexing)
     * @return true if the card is successfully deleted, false if the index is
     *         invalid or no card exists at that position
     */
    public boolean deleteCard(int index) {

        if (checkIndex(index) && collection.get(index) != null) {

            collection.remove(index);

            return true;

        }

        return false;

    }

    /**
     * Description: Gets a matrix representation of the Pokedex grouped by Pokémon
     * type.
     * The matrix is created using the MatrixHandler instance and includes all cards
     * in the Pokedex.
     * 
     * Precondition: The pokedex ArrayList must be initialized and may contain Card
     * objects.
     * Precondition: The matrixHandler MatrixHandler must be initialized.
     * 
     * @return A String containing the matrix representation of the Pokedex grouped
     *         by type.
     */
    public String getPokedexByType() {

        return matrixHandler.generateMatrixByType(collection);

    }

    /**
     * Description: Gets a matrix representation of the Pokedex grouped by Pokémon
     * type and rarity.
     * The matrix is created using the MatrixHandler instance and includes all cards
     * in the Pokedex.
     * 
     * Precondition: The pokedex ArrayList must be initialized and may contain Card
     * objects.
     * Precondition: The matrixHandler MatrixHandler must be initialized.
     * 
     * @return A String containing the matrix representation of the Pokedex grouped
     *         by type and rarity.
     */
    public String getPokedexByTypeAndRarity() {

        return matrixHandler.generateMatrixByTypeAndRarity(collection);

    }

    /**
     * Generates a summary list of all items in the collection following the format:
     * "ID-Type-Subtype-Rarity". Each item is listed on a separate line.
     * 
     * Type can be: Card or Accessory
     * Subtype can be: Pokemon, Trainer, Energy, Coin, or Die
     * 
     * Precondition: The collection ArrayList must be initialized.
     * 
     * @return A String containing the formatted list of all collection items with
     *         their ID, type, subtype, and rarity, or an empty string if the
     *         collection
     *         is empty
     */
    public String getCollectionSummary() {

        String summary = "";

        for (Collectable collectable : collection) {
            if (collectable != null) {
                String id = collectable.getId();
                String rarity = collectable.getRarity().toString();
                String type;
                String subtype;

                // Determine type and subtype
                if (collectable instanceof Card) {
                    type = "Card";

                    if (collectable instanceof Pokemon) {
                        subtype = "Pokemon";
                    } else if (collectable instanceof Energy) {
                        subtype = "Energy";
                    } else if (collectable instanceof Trainer) {
                        subtype = "Trainer";
                    } else {
                        subtype = "Unknown";
                    }
                } else if (collectable instanceof Accesory) {
                    type = "Accessory";

                    if (collectable instanceof Coin) {
                        subtype = "Coin";
                    } else if (collectable instanceof Die) {
                        subtype = "Die";
                    } else {
                        subtype = "Unknown";
                    }
                } else {
                    type = "Unknown";
                    subtype = "Unknown";
                }

                // Add formatted line to summary
                summary += id + "-" + type + "-" + subtype + "-" + rarity + "\n";
            }
        }

        return summary;
    }

    /**
     * Calculates the total sum of all prices in the collection.
     * Includes prices from all Priceable items in the collection.
     * 
     * Precondition: The collection ArrayList must be initialized.
     * 
     * @return The sum of all prices in the collection. Returns 0.0 if the
     *         collection is empty or contains no priced items.
     */
    public double getTotalCollectionPrice() {

        double totalPrice = 0.0;

        for (Collectable collectable : collection) {
            if (collectable != null) {

                if (collectable instanceof Priceable) {

                    totalPrice += ((Priceable) collectable).getPrice();
                }
            }
        }

        return totalPrice;
    }

    /**
     * Retrieves detailed information for all collection items with a price
     * exceeding the specified threshold value.
     * 
     * Displays complete information for each item that surpasses the given price,
     * including all attributes from the toString() method.
     * Each item's details are separated by a line break.
     * 
     * Precondition: The collection ArrayList must be initialized.
     * 
     * @param minPrice The threshold price value. Only items with price greater
     *                 than this value will be included in the result.
     * @return A String containing the detailed information of all items exceeding
     *         the threshold, formatted with each item on separate lines. Returns
     *         an empty string if no items exceed the threshold or the collection
     *         is empty.
     */
    public String getItemsAbovePrice(double minPrice) {

        String details = "";
        int count = 1;

        for (Collectable collectable : collection) {
            if (collectable != null) {
                double itemPrice = 0.0;
                boolean hasPrice = false;

                if (collectable instanceof Priceable) {
                    itemPrice = ((Priceable) collectable).getPrice();
                    hasPrice = true;
                }

                // If item has a price and exceeds the threshold, add its details
                if (hasPrice && itemPrice > minPrice) {
                    details += count + ". " + collectable.toString() + "\n\n";
                    count++;
                }
            }
        }

        if (details.equals("")) {
            return "No hay elementos en la coleccion que superen el precio proporcionado";

        }

        return details;
    }

}
