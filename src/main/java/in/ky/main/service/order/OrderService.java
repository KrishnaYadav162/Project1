package in.ky.main.service.order;

import in.ky.main.dto.OrderDto;
import in.ky.main.enums.OrderStatus;
import in.ky.main.exceptions.ResourceNotFoundException;
import in.ky.main.model.Cart;
import in.ky.main.model.CartItem;
import in.ky.main.model.Order;
import in.ky.main.model.OrderItem;
import in.ky.main.model.Product;
import in.ky.main.repository.OrderRepository;
import in.ky.main.repository.ProductRepository;
import in.ky.main.service.cart.CartService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService implements IOrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final CartService cartService;
    private final ModelMapper modelMapper;


    @Transactional
    @Override
    public Order placeOrder(Long userId) {
        Cart cart   = cartService.getCartByUserId(userId);
        Order order = createOrder(cart);
        List<OrderItem> orderItemList = createOrderItems(order, cart);
        order.setOrderItems(new HashSet<>(orderItemList));
        order.setTotalAmount(calculateTotalAmount(orderItemList));
        Order savedOrder = orderRepository.save(order);
        cartService.clearCart(cart.getId());
        return savedOrder;
    }

    private Order createOrder(Cart cart) {
        Order order = new Order();
       order.setUser(cart.getUser());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setOrderDate(LocalDate.now());
        return  order;
    }

    private List<OrderItem> createOrderItems(Order order, Cart cart) {
    	 List<OrderItem> orderItems = new ArrayList<>();

    	    for (CartItem cartItem : cart.getItems()) {

    	        Product product = cartItem.getProduct();
    	        int updatedInventory = product.getInventory() - cartItem.getQuantity();
    	        product.setInventory(updatedInventory);

    	        productRepository.save(product);

    	        OrderItem orderItem = new OrderItem(
    	                order,
    	                product,
    	                cartItem.getQuantity(),
    	                cartItem.getUnitPrice() );

    	        orderItems.add(orderItem);
    	    }

    	    return orderItems;
    	}
     private BigDecimal calculateTotalAmount(List<OrderItem> orderItemList) {
    	 BigDecimal totalAmount=BigDecimal.ZERO;
    	 for(OrderItem item:orderItemList) {
    		 BigDecimal itemTotal=item.getPrice().multiply(new BigDecimal(item.getQuantity()));
    		 totalAmount=totalAmount.add(itemTotal);
    		 }
    	 return totalAmount;
     }

    @Override
    public OrderDto getOrder(Long orderId) {
    	Order order=orderRepository.findById(orderId)
    			.orElseThrow(()->new ResourceNotFoundException("Order not Found"));
        return convertToDto(order);
    }

    @Override
    public List<OrderDto> getUserOrders(Long userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDto> orderDtos=new ArrayList<>();
        for(Order order:orders) {
        	orderDtos.add(convertToDto(order));
        }
        return  orderDtos;
    }

    private OrderDto convertToDto(Order order) {
        return modelMapper.map(order, OrderDto.class);
    }
}