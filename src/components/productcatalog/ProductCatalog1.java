package components.productcatalog;

import java.util.HashMap;

/**
 * {@code ProductCatalog} represented as a {@link java.util.HashMap
 * java.util.HashMap} with implementations of primary methods.
 */
public class ProductCatalog1 extends ProductCatalogSecondary {

    /*
     * Private members
     */

    /**
     * Representation of {@code this}.
     */
    private HashMap<Integer, Product> rep;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new HashMap<>();
    }

}
