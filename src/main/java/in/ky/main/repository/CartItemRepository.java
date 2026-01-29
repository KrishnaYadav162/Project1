package in.ky.main.repository;

import in.ky.main.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    void deleteAllByCart_Id(Long id);
}
