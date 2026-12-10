package components.productcatalog;

/**
 * {@code ProductCatalogKernel} enhanced with secondary methods.
 */
public interface ProductCatalog extends ProductCatalogKernel {
    /**
     * Returns whether this {@code ProductCatalog} contains a product with the
     * given ID.
     *
     * @param id
     *            the product ID to check
     * @return whether the catalog has a matching product
     */
    boolean has(int id);

    /**
     * Returns whether this {@code ProductCatalog} contains the given product.
     *
     * @param p
     *            the product to check
     * @return whether the catalog has a matching product
     */
    boolean has(Product p);

    /**
     * Removes a product from this {@code ProductCatalog} given a Product
     * reference.
     *
     * @param p
     *            the product to remove
     * @ensures this catalog
     */
    void remove(Product p);

    /**
     * Sets the price of the {@code Product} with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param price
     *            the new price to set
     */
    void setPrice(int id, float price);

    /**
     * Sets the name of the {@code Product} with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param name
     *            the new name to set
     */
    void setName(int id, String name);

    /**
     * Sets the description of the product with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param description
     *            the new description to set
     */
    void setDescription(int id, String description);

    /**
     * Searches the catalog for products with names and descriptions matching
     * the given query.
     *
     * @param query
     *            the search query
     * @param n
     *            the maximum number of results to return
     * @ensures the returned array is of size n and contains results matching
     *          the query
     * @return an array of matching products
     */
    Product[] search(String query, int n);
}
