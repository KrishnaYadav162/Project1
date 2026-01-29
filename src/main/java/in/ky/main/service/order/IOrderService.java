package in.ky.main.service.order;

import in.ky.main.dto.OrderDto;
import in.ky.main.model.Order;

import java.util.List;

public interface IOrderService {
    Order placeOrder(Long userId);
    OrderDto getOrder(Long orderId);
    List<OrderDto> getUserOrders(Long userId);
}