package components.productcatalog;

import java.util.HashMap;
import java.util.Map;

/**
 * {@code ProductCatalog} represented as a {@link java.util.HashMap
 * java.util.HashMap} with implementations of primary methods.
 */
public final class ProductCatalog1 extends ProductCatalogSecondary {
    /**
     * Representation of {@code this}.
     */
    private HashMap<Integer, Product> rep;

    /**
     * The next ID that will be used when adding a {@code Product} to
     * {@code this}.
     */
    private int maxId = 0;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new HashMap<>();
    }

    /**
     * No-argument constructor.
     */
    public ProductCatalog1() {
        this.createNewRep();
    }

    @Override
    public void add(int id, Product p) {
        p.setId(id);
        this.rep.put(id, p);
    }

    @Override
    public Product remove(int id) {
        return this.rep.remove(id);
    }

    @Override
    public boolean has(int id) {
        return this.rep.containsKey(id);
    }

    @Override
    public Product get(int id) {
        Product get = null;
        for (Map.Entry<Integer, Product> entry : this.rep.entrySet()) {
            if (entry.getKey() == id) {
                get = entry.getValue();
                break;
            }
        }
        assert get != null : "Violation of: this must contain product p where p.id = id";
        return get;
    }

    @Override
    public int size() {
        return this.rep.size();
    }

    @Override
    public int maxId() {
        return this.maxId;
    }

    @Override
    public Product removeAny() {
        assert this.rep.size() > 0 : "Violation of: this.size > 0";
        Map.Entry<Integer, Product> entry = this.rep.entrySet().iterator()
                .next();
        this.rep.remove(entry.getKey());
        return entry.getValue();
    }

    @Override
    public void clear() {
        this.rep.clear();
        this.maxId = 0;
    }

    @Override
    public ProductCatalog newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public void transferFrom(ProductCatalog c) {
        this.clear();
        for (int i = 0; i < c.maxId(); i++) {
            if (c.has(i)) {
                this.add(i, c.get(i));
            }
        }
        this.maxId = c.maxId();
        c.clear();
    }
}
