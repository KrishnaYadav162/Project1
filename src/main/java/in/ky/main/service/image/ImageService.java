package in.ky.main.service.image;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.rowset.serial.SerialBlob;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import in.ky.main.dto.ImageDto;
import in.ky.main.exceptions.ResourceNotFoundException;
import in.ky.main.model.Image;
import in.ky.main.model.Product;
import in.ky.main.repository.ImageRepository;
import in.ky.main.service.product.IProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ImageService implements IImageService{
	
	private final ImageRepository imageRepository;
	
	private final IProductService productService;

	@Override
	public Image getImageById(Long id) {
		
		return imageRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("No image found with id: "+id));
	}

	@Override
	public void deleteImageById(Long id) {
		Image image=imageRepository.findById(id)
				.orElseThrow(()->new ResourceNotFoundException("No image found with id: "+id));
		imageRepository.delete(image);
	}

	@Override
    public List<ImageDto> saveImages(List<MultipartFile> files, Long productId) {
        Product product = productService.getProductById(productId);

        List<ImageDto> savedImageDto = new ArrayList<>();
        for (MultipartFile file : files) {
            try {
                Image image = new Image();
                image.setFileName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

                String buildDownloadUrl = "/api/v1/images/image/download/";
                String downloadUrl = buildDownloadUrl+image.getId();
                image.setDownloadUrl(downloadUrl);
               Image savedImage = imageRepository.save(image);

               savedImage.setDownloadUrl(buildDownloadUrl+savedImage.getId());
               imageRepository.save(savedImage);

               ImageDto imageDto = new ImageDto();
               imageDto.setImageId(savedImage.getId());
               imageDto.setImageName(savedImage.getFileName());
               imageDto.setDownloadUrl(savedImage.getDownloadUrl());
               savedImageDto.add(imageDto);

            }   catch(IOException | SQLException e){
                throw new RuntimeException(e.getMessage());
            }
        }
        return savedImageDto;
    }

	@Override
	public void updateImage(Long imageId,MultipartFile file) {
		
		Image image=getImageById(imageId);
		try {
		image.setFileName(file.getOriginalFilename());
		image.setFileType(file.getContentType());
		image.setImage(new SerialBlob(file.getBytes()));
		imageRepository.save(image);
		}catch(IOException | SQLException e) {
			throw new RuntimeException(e.getMessage());
		}
	}

}
