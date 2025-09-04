package ra.md4_ss05_ex05.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss05_ex05.model.entity.Product;

import java.util.List;

@Repository
public interface IProductRepo {
List<Product> findAll();
}
