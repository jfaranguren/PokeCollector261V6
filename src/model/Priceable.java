package model;

/**
 * Interface for objects that have a price value.
 * Implementing classes are considered priceable items that can be valued
 * and potentially bought or sold.
 * 
 */
public interface Priceable {

    /**
     * Gets the price of the priceable item.
     * 
     * @return The price value of the item
     */
    public abstract double getPrice();
    
}
