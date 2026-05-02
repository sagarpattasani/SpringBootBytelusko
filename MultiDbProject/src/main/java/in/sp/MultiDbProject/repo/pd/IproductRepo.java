package in.sp.MultiDbProject.repo.pd;


import org.springframework.data.jpa.repository.JpaRepository;


import in.sp.MultiDbProject.model.product.Product;


public interface IproductRepo extends JpaRepository<Product, Integer> {

}
