package in.ky.main.request;

import java.math.BigDecimal;
import java.util.List;

import in.ky.main.model.Category;
import in.ky.main.model.Image;

import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
public class AddProductRequest {

	private Long id;
	private String name;
	private String description;
	private BigDecimal price;
	private int inventory;
	private String brand;
	private Category category;
	
	
}
