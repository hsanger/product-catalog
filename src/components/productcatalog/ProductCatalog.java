package components.productcatalog;

/**
 * {@code ProductCatalogKernel} enhanced with secondary methods.
 */
public interface ProductCatalog extends ProductCatalogKernel {
    /**
     * Adds a {@code Product} to {@code this}. Uses the ID provided by
     * {@code maxId()}.
     *
     * @param p
     *            the product to add
     * @updates p, this
     * @ensures {@code this} contains the supplied {@code Product}; p.id =
     *          this.maxId
     */
    void add(Product p);

    /**
     * Returns whether {@code this} contains the given product.
     *
     * @param p
     *            the product to check
     * @ensures has = {@code this} contains p
     * @return whether {@code this} has a matching product
     */
    boolean has(Product p);

    /**
     * Removes a product from {@code this} given a Product reference.
     *
     * @param p
     *            the product to remove
     * @requires {@code this} contains p
     * @ensures {@code this} no longer contains p
     */
    void remove(Product p);

    /**
     * Sets the price of the {@code Product} with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param price
     *            the new price to set
     * @requires {@code this} contains product p where p.id = id
     * @ensures p.price = price
     */
    void setPrice(int id, float price);

    /**
     * Sets the name of the {@code Product} with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param name
     *            the new name to set
     * @requires {@code this} contains product p where p.id = id
     * @ensures p.name = name
     */
    void setName(int id, String name);

    /**
     * Sets the description of the product with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param description
     *            the new description to set
     * @requires {@code this} contains product p where p.id = id
     * @ensures p.description = description
     */
    void setDescription(int id, String description);

    /**
     * Sets the category of the product with the given ID.
     *
     * @param id
     *            the ID of the product to alter
     * @param category
     *            the new category to set
     * @requires {@code this} contains product p where p.id = id
     * @ensures p.category = category
     */
    void setCategory(int id, Category category);

    /**
     * Searches {@code this} for products with names and descriptions matching
     * the given query.
     *
     * @param query
     *            the search query
     * @param n
     *            the maximum number of results to return
     * @ensures search.length <= n AND search contains results matching the
     *          query
     * @return an array of matching products
     */
    Product[] search(String query, int n);
}
