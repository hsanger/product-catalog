package components.productcatalog;

import components.standard.Standard;

/**
 * Represents
 *
 * @author Henry Sanger
 */
public interface ProductCatalogKernel extends Standard<ProductCatalog> {

    /** Represents a product in the catalog. */
    class Product {
        /** Unique, numeric ID of this {@code Product}. */
        private int id;

        /** Name of this {@code Product}. */
        private String name;

        /** Brief description of this {@code Product}. */
        private String description;

        /** Category that this {@code Product} belongs to. */
        private Category category;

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
        HEALTH, HOME, INDUSTRIAL, MOVIES, MUSIC, OFFICE, PET, TOYS
    }

    /**
     * Adds a {@code Product} to this {@code ProductCatalog}.
     *
     * @param p
     *            the product to add
     * @ensures this catalog contains the supplied {@code Product}
     */
    void add(Product p);

    /**
     * Removes a {@code Product} from this {@code ProductCatalog} by ID and returns it.
     * @param id the ID of the product to remove
     * @requires this catalog must contain a product with the given ID
     * @ensures this catalog no longer contains a product with the given ID AND
     * @return the product with the given ID
     */
    Product remove(int id)`:

    Product get(int id)`: Gets a product from the catalog by ID and returns it, or null if it doesn't exist.

    int size()`: Returns the size of the catalog.

    int maxId()`: Returns the largest ID in the catalog.
    Product removeAny()`: Removes some product from the catalog and returns it.
}
