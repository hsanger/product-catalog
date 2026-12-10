package components.productcatalog;

/**
 * Layered implementations of secondary methods for
 * {@code ProductCatalogSecondary}.
 */
public abstract class ProductCatalogSecondary implements ProductCatalog {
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
    @Override
    public void add(Product p) {
        this.add(this.maxId(), p);
    }

    /**
     * Returns whether {@code this} contains the given product.
     *
     * @param p
     *            the product to check
     * @ensures has = {@code this} contains p
     * @return whether {@code this} has a matching product
     */
    @Override
    public boolean has(Product p) {
        boolean has = false;
        for (int i = 0; i < this.maxId(); i++) {
            if (this.has(i) && this.get(i) == p) {
                has = true;
                break;
            }
        }
        return has;
    }

    /**
     * Removes a product from {@code this} given a Product reference.
     *
     * @param p
     *            the product to remove
     * @requires {@code this} contains p
     * @ensures {@code this} no longer contains p
     */
    @Override
    public void remove(Product p) {
        this.remove(p.id());
    }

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
    @Override
    public void setPrice(int id, float price) {
        this.get(id).setPrice(price);
    }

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
    @Override
    public void setName(int id, String name) {
        this.get(id).setName(name);
    }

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
    @Override
    public void setDescription(int id, String description) {
        this.get(id).setDescription(description);
    }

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
    @Override
    public void setCategory(int id, Category category) {
        this.get(id).setCategory(category);
    }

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
    @Override
    public Product[] search(String query, int n) {
        String queryLower = query.toLowerCase();
        Product[] search = new Product[n];
        int searchIdx = 0;
        for (int i = 0; i < this.maxId(); i++) {
            if (this.has(i)) {
                Product p = this.get(i);
                if (p.name().toLowerCase().contains(queryLower)
                        || p.description().toLowerCase().contains(queryLower)) {
                    search[searchIdx] = p;
                    searchIdx++;
                }
            }
        }
        return search;
    }
}
