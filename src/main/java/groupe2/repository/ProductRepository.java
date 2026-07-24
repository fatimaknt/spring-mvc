package groupe2.repository;



import groupe2.entity.Product;

import java.util.List;

public interface ProductRepository {
    Product save(Product product);

    List<Product> findAll();

    Product findById(Long id);

    void delete(Long id);
}
