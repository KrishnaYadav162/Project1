package in.ky.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ky.main.model.Image;

public interface ImageRepository extends JpaRepository<Image, Long>{

	List<Image> findByProductId(Long id);
}
