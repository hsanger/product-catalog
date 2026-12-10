package components.productcatalog;

import components.standard.Standard;

/**
 * Represents a catalog of products and their prices, similar to an old
 * mail-order catalog.
 *
 * @author Henry Sanger
 */
public interface ProductCatalogKernel extends Standard<ProductCatalog> {

    /** Represents a product in {@code this}. */
    class Product {
        /** Unique, numeric ID of this {@code Product}. */
        private int id;

        /** Name of this {@code Product}. */
        private String name;

        /** Brief description of this {@code Product}. */
        private String description;

        /** Category that this {@code Product} belongs to. */
        private Category category;

        /** Price of this {@code Product}. */
        private float price;

        /**
         * Gets the ID of this {@code Product}.
         *
         * @ensures id is the ID of the product
         * @return the ID of the product
         */
        public int id() {
            return this.id;
        }

        /**
         * This method should only be used by the implementer.
         *
         * @param id
         *            the new ID of the product
         */
        protected void setId(int id) {
            this.id = id;
        }

        /**
         * Gets the name of this {@code Product}.
         *
         * @ensures name is the name of the product
         * @return the name of the product
         */
        public String name() {
            return this.name;
        }

        /**
         * Sets the name of this {@code Product}.
         *
         * @ensures this.name = name
         * @param name
         *            the new name of the product
         */
        public void setName(String name) {
            this.name = name;
        }

        /**
         * Gets the description of this {@code Product}.
         *
         * @ensures description is the description of the product
         * @return the description of the product
         */
        public String description() {
            return this.description;
        }

        /**
         * Sets the description of this {@code Product}.
         *
         * @ensures this.description = description
         * @param description
         *            the new description of the product
         */
        public void setDescription(String description) {
            this.description = description;
        }

        /**
         * Gets the category of this {@code Product}.
         *
         * @ensures category is the category of the product
         * @return the category of the product
         */
        public Category category() {
            return this.category;
        }

        /**
         * Sets the category of this {@code Product}.
         *
         * @ensures this.category = category
         * @param category
         *            the new category of the product
         */
        public void setCategory(Category category) {
            this.category = category;
        }

        /**
         * Gets the price of this {@code Product}.
         *
         * @ensures price is the price of the product
         * @return the price of the product
         */
        public float price() {
            return this.price;
        }

        /**
         * Sets the price of this {@code Product}.
         *
         * @ensures this.price = price
         * @param price
         *            the new price of the product
         */
        public void setPrice(float price) {
            this.price = price;
        }
    }

    /**
     * Categories that a Product can have. Loosely based on Amazon's categories.
     */
    enum Category {
        /** Automotive (cars, parts, etc). */
        AUTO,
        /** Appliances (fridges, washers, dishwashers, etc). */
        APPLIANCES,
        /** Video games, board games, etc. */
        GAMES,
        /** Lotion, makeup, etc. */
        BEAUTY,
        /** Physical and digital books. */
        BOOKS,
        /** Clothes and shoes. */
        CLOTHING,
        /** All electronics. */
        ELECTRONICS,
        /** All groceries. */
        GROCERIES,
        /** Medicine, supplements, etc. */
        HEALTH,
        /** Items for the home. */
        HOME,
        /** Industrial-grade items. */
        INDUSTRIAL,
        /** Movies and TV shows. */
        MOVIES,
        /** Digital music, CDs, and vinyl. */
        MUSIC,
        /** Office supplies. */
        OFFICE,
        /** Pet food, toys, etc. */
        PET,
        /** Children's toys. */
        TOYS,
        /** Anything that doesn't fit in the other categories. */
        OTHER
    }

    /**
     * Adds a {@code Product} to {@code this}.
     *
     * @param id
     *            the ID of the product to add
     * @param p
     *            the product to add
     * @updates p, this
     * @requires catalog does not contain product p where p.id = id
     * @ensures {@code this} contains the supplied {@code Product}; p.id =
     *          this.maxId
     */
    void add(int id, Product p);

    /**
     * Removes a {@code Product} from {@code this} by ID and returns it.
     *
     * @param id
     *            the ID of the product to remove
     * @requires id >= 0, catalog contains product p where p.id = id
     * @ensures {@code this} no longer contains product p where p.id = id AND
     *          remove.id = id
     * @return the product with the given ID
     */
    Product remove(int id);

    /**
     * Returns whether {@code this} contains a product with the given ID.
     *
     * @param id
     *            the product ID to check
     * @requires id >= 0
     * @ensures has = {@code this} contains product p where p.id = id
     * @return whether {@code this} has a matching product
     */
    boolean has(int id);

    /**
     * Gets a {@code Product} from {@code this} by ID and returns it.
     *
     * @param id
     *            the ID of the product to get
     * @requires id >= 0, {@code this} contains product p where p.id = id
     * @ensures get.id = id
     * @return the matching product from {@code this}
     */
    Product get(int id);

    /**
     * Returns the number of products in {@code this}.
     *
     * @ensures size = the number of products in {@code this}
     * @return the number of products in {@code this}
     */
    int size();

    /**
     * Returns the largest ID that is or was in {@code this}, plus one.
     *
     * @ensures maxId = the largest ID that was ever present in {@code this} + 1
     * @return the largest seen ID in {@code this} + 1
     */
    int maxId();

    /**
     * Removes some {@code Product} from {@code this} and returns it.
     *
     * @requires this.size > 0
     * @ensures removeAny was in {@code this} AND removeAny is no longer in
     *          {@code this}
     * @return the product that was removed
     */
    Product removeAny();
}
