package in.ky.main.repository;

import in.ky.main.model.Cart;
import in.ky.main.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
    
	Cart findByUserId(Long userId);
}