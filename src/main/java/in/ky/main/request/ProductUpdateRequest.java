package in.ky.main.request;

import java.math.BigDecimal;

import in.ky.main.model.Category;

import lombok.Data;

@Data
public class ProductUpdateRequest {

	private Long id;
	private String name;
	private String description;
	private BigDecimal price;
	private int inventory;
	private String brand;
	private Category category;
}
