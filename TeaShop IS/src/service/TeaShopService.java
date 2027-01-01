package Service;

import Model.TeaProduct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class TeaShopService {
    private final List<TeaProduct> catalog = new ArrayList<>();

    public void addProduct(TeaProduct product) {
        if (product != null) {
            catalog.add(product);
        }
    }

    public Optional<TeaProduct> findByName(String name) {
        return catalog.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<TeaProduct> getAllProducts() {
        return Collections.unmodifiableList(catalog);
    }
}
