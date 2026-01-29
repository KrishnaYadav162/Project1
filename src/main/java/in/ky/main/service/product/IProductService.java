package in.ky.main.service.product;

import java.util.List;

import in.ky.main.dto.ProductDto;
import in.ky.main.model.Product;
import in.ky.main.request.AddProductRequest;
import in.ky.main.request.ProductUpdateRequest;

public interface IProductService {

	Product addProduct(AddProductRequest request);
	Product getProductById(Long id);
	void deleteProductById(Long id);
	Product updateProduct(ProductUpdateRequest product,Long productId);
	List<Product> getAllProducts();
	List<Product> getProductsByCategory(String category);
	List<Product> getProductsByBrand(String brand);
	List<Product> getProductsByCategoryAndBrand(String category,String brand);
	List<Product> getProductsByName(String name);
	List<Product> getProductsByBrandAndName(String brand,String name);
	
	Long countProductsByBrandAndName(String brand,String name);
	
	List<ProductDto> getConvertedProducts(List<Product> products);
	
	ProductDto convertToDto(Product product);
}
