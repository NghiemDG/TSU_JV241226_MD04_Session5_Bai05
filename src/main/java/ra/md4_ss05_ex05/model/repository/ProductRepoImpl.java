package ra.md4_ss05_ex05.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss05_ex05.model.entity.Product;
import ra.md4_ss05_ex05.model.utils.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepoImpl implements IProductRepo {
    @Override
    public List<Product> findAll() {
        Connection con = null;
        CallableStatement callSt = null;
        ResultSet rs = null;
        List<Product> products = new ArrayList<Product>();
        try {
            con = ConnectionDB.getConnection();
            callSt = con.prepareCall("call getProducts()");
            rs = callSt.executeQuery();
            while(rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setProductName(rs.getString("productName"));
                product.setPrice(rs.getFloat("price"));
                product.setStock(rs.getInt("stock"));
                product.setDescription(rs.getString("description"));
                products.add(product);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            ConnectionDB.closeConnection(con, callSt);
        }
        return products;
    }
}
