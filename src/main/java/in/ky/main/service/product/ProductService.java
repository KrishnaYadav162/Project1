package in.ky.main.service.product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import in.ky.main.dto.ImageDto;
import in.ky.main.dto.ProductDto;
import in.ky.main.exceptions.ProductNotFoundException;
import in.ky.main.model.Category;
import in.ky.main.model.Image;
import in.ky.main.model.Product;
import in.ky.main.repository.CategoryRepository;
import in.ky.main.repository.ImageRepository;
import in.ky.main.repository.ProductRepository;
import in.ky.main.request.AddProductRequest;
import in.ky.main.request.ProductUpdateRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService implements IProductService{
	
	
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	private final ModelMapper modelMapper;
	private final ImageRepository imageRepository;

	@Override
	public Product addProduct(AddProductRequest request) {
		Category category=categoryRepository.findByName(request.getCategory().getName());
		if(category==null) {
			category=new Category(request.getCategory().getName());
			category=categoryRepository.save(category);
		}
		request.setCategory(category);
		return productRepository.save(createProduct(request, category));
	}
	private Product createProduct(AddProductRequest request,Category category) {
		return new Product(request.getName(),
				           request.getBrand(),
				           request.getPrice(),
				           request.getInventory(),
				           request.getDescription(),category);
	}

	@Override
	public Product getProductById(Long id) {
		
		return productRepository.findById(id)
				.orElseThrow(()->new ProductNotFoundException("Product not found!"));
	}

	@Override
	public void deleteProductById(Long id) {
		Product product=productRepository.findById(id)
				.orElseThrow(()->new ProductNotFoundException("product not found"));
		
		productRepository.delete(product);
	}

	@Override
	public Product updateProduct(ProductUpdateRequest request, Long productId) {
		Product existingProduct=productRepository.findById(productId)
				.orElseThrow(()->new ProductNotFoundException("Product not found!"));
		updateExistingProduct(existingProduct, request);
		return productRepository.save(existingProduct);
	}
	private Product updateExistingProduct(Product existingProduct,ProductUpdateRequest request) {
		existingProduct.setName(request.getName());
		existingProduct.setBrand(request.getBrand());
		existingProduct.setPrice(request.getPrice());
		existingProduct.setInventory(request.getInventory());
		existingProduct.setDescription(request.getDescription());
		
		Category category=categoryRepository.findByName(request.getCategory().getName());
		existingProduct.setCategory(category);
		return existingProduct;
	}

	@Override
	public List<Product> getAllProducts() {
		
		return productRepository.findAll();
	}

	@Override
	public List<Product> getProductsByCategory(String category) {
		
		return productRepository.findByCategoryName(category);
	}

	@Override
	public List<Product> getProductsByBrand(String brand) {
		
		return productRepository.findByBrand(brand);
	}

	@Override
	public List<Product> getProductsByCategoryAndBrand(String category, String brand) {
		
		return productRepository.findByCategoryNameAndBrand(category,brand);
	}

	@Override
	public List<Product> getProductsByName(String name) {
		
		return productRepository.findByName(name);
	}

	@Override
	public List<Product> getProductsByBrandAndName(String brand, String name) {
		
		return productRepository.findByBrandAndName(brand,name);
	}

	@Override
	public Long countProductsByBrandAndName(String brand, String name) {
	
		return productRepository.countByBrandAndName(brand,name);
	}
	
	@Override
    public List<ProductDto> getConvertedProducts(List<Product> products) {
      List<ProductDto> productDtos=new ArrayList<>();
      for(Product product:products) {
    	  ProductDto dto=convertToDto(product);
    	  productDtos.add(dto);
      }
      return productDtos;
    }

    @Override
    public ProductDto convertToDto(Product product) {
        ProductDto productDto = modelMapper.map(product, ProductDto.class);
        List<Image> images = imageRepository.findByProductId(product.getId());
        List<ImageDto> imageDtos =new ArrayList<>();
                for(Image image:images) {
                	ImageDto dto=modelMapper.map(image,ImageDto.class);
                	imageDtos.add(dto);
                }
                productDto.setImages(imageDtos);
                return productDto;
    }

}
