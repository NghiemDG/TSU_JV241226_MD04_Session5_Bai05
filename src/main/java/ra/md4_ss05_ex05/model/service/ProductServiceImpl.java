package ra.md4_ss05_ex05.model.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss05_ex05.model.entity.Product;
import ra.md4_ss05_ex05.model.repository.ProductRepoImpl;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService{
@Autowired
    ProductRepoImpl productRepo;
    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

}
