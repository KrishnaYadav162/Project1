package in.ky.main.service.image;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import in.ky.main.dto.ImageDto;
import in.ky.main.model.Image;

public interface IImageService {

	Image getImageById(Long id);
	void deleteImageById(Long id);
	List<ImageDto> saveImages(List<MultipartFile> file,Long productId);
	void updateImage(Long imageId,MultipartFile file);
}
