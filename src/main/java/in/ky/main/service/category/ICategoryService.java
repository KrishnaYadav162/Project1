package in.ky.main.service.category;

import java.util.List;

import in.ky.main.model.Category;

public interface ICategoryService {

	Category getCategoryById(Long id);
	Category getCategoryByName(String name);
	List<Category> getAllCategories();
	Category addCategory(Category category);
	Category updateCategory(Category category,Long id);
	void deleteCategoryById(Long id);
}
