package in.ky.main.service.category;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import in.ky.main.exceptions.AlreadyExistsException;
import in.ky.main.exceptions.ResourceNotFoundException;
import in.ky.main.model.Category;
import in.ky.main.repository.CategoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService implements ICategoryService{

	private final CategoryRepository categoryRepository;
	@Override
	public Category getCategoryById(Long id) {
		
		return categoryRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Category not found!"));
	}

	@Override
	public Category getCategoryByName(String name) {
		
		return categoryRepository.findByName(name);
	}

	@Override
	public List<Category> getAllCategories() {
		return categoryRepository.findAll();
	}

	@Override
	public Category addCategory(Category category) {
	
		boolean exists=categoryRepository.existsByName(category.getName());
		if(exists) {
		 throw new AlreadyExistsException(category.getName()+"already exist");
		}
		return categoryRepository.save(category);
	}

	@Override
	public Category updateCategory(Category category,Long id) {
		Category oldCategory=categoryRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Category not found!"));
		oldCategory.setName(category.getName());
		return categoryRepository.save(oldCategory);
		
	}

	@Override
	public void deleteCategoryById(Long id) {
		Category category=categoryRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("Category not found!"));
		
		categoryRepository.delete(category);
		
	}

}
