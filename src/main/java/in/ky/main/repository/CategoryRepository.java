package in.ky.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ky.main.model.Category;

public interface CategoryRepository extends JpaRepository<Category,Long>{

	Category findByName(String name);

	boolean existsByName(String name);

}
