package in.ky.main.service.cart;

import in.ky.main.exceptions.ResourceNotFoundException;
import in.ky.main.model.Cart;
import in.ky.main.model.CartItem;
import in.ky.main.model.Product;
import in.ky.main.repository.CartItemRepository;
import in.ky.main.repository.CartRepository;
import in.ky.main.service.product.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartItemService  implements ICartItemService{
    private final CartItemRepository cartItemRepository;
    private final CartRepository cartRepository;
    private final IProductService productService;
    private final ICartService cartService;
    
    @Override
    public void addItemToCart(Long cartId, Long productId, int quantity) {
        //1. Get the cart
        //2. Get the product
        //3. Check if the product already in the cart
        //4. If Yes, then increase the quantity with the requested quantity
        //5. If No, then initiate a new CartItem entry.
        Cart cart = cartService.getCart(cartId);
        Product product = productService.getProductById(productId);
        CartItem cartItem=null;
        for(CartItem item:cart.getItems()) {
        	if(item.getProduct().getId().equals(productId)) {
        		cartItem=item;
        		break;
        	}
        }
        if(cartItem==null) {
        	cartItem=new CartItem();
        	cartItem.setCart(cart);
        	cartItem.setProduct(product);
        	cartItem.setQuantity(quantity);
        	cartItem.setUnitPrice(product.getPrice());
        }
        else {
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        }
        cartItem.setTotalPrice();
        cart.addItem(cartItem);
        cartItemRepository.save(cartItem);
        cartRepository.save(cart);
    }

    @Override
    public void removeItemFromCart(Long cartId, Long productId) {
        Cart cart = cartService.getCart(cartId);
        CartItem itemToRemove = getCartItem(cartId, productId);
        cart.removeItem(itemToRemove);
        cartRepository.save(cart);
    }

    @Override
    public void updateItemQuantity(Long cartId, Long productId, int quantity) {
        Cart cart = cartService.getCart(cartId);
        for(CartItem item:cart.getItems()) {
        	if(item.getProduct().getId().equals(productId)) {
        		item.setQuantity(quantity);
        		item.setUnitPrice(item.getProduct().getPrice());
        		item.setTotalPrice();
        		break;
        	}
        }
        BigDecimal totalAmount=BigDecimal.ZERO;
        for(CartItem item:cart.getItems()) {
        	totalAmount=totalAmount.add(item.getTotalPrice());
        	
        }
        cart.setTotalAmount(totalAmount);
        cartRepository.save(cart);
    }

    @Override
    public CartItem getCartItem(Long cartId, Long productId) {
        Cart cart = cartService.getCart(cartId);
        for(CartItem item:cart.getItems()) {
        	if(item.getProduct().getId().equals(productId)) {
        		return item;
        	}
        }
        throw new ResourceNotFoundException("Item not found");
    }
}