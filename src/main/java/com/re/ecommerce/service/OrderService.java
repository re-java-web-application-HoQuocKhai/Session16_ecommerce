package com.re.ecommerce.service;

import com.re.ecommerce.dto.CartItem;
import com.re.ecommerce.dto.CheckoutDTO;
import com.re.ecommerce.dto.ShoppingCart;
import com.re.ecommerce.entity.*;
import com.re.ecommerce.repository.OrderRepository;
import com.re.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order placeOrder(User user, ShoppingCart cart, CheckoutDTO checkoutDTO) {
        Order order = Order.builder()
                .user(user)
                .totalAmount(cart.getTotalAmount())
                .status(OrderStatus.CONFIRMED)
                .shippingName(checkoutDTO.getShippingName())
                .shippingPhone(checkoutDTO.getShippingPhone())
                .shippingAddress(checkoutDTO.getShippingAddress())
                .build();

        List<OrderDetail> details = new ArrayList<>();

        for (CartItem cartItem : cart.getCartItems()) {
            Product product = productRepository.findById(cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

            if (product.getStockQuantity() < cartItem.getQuantity()) {
                throw new RuntimeException("Sản phẩm " + product.getName() + " không đủ số lượng");
            }

            product.setStockQuantity(product.getStockQuantity() - cartItem.getQuantity());
            productRepository.save(product);

            OrderDetail detail = OrderDetail.builder()
                    .order(order)
                    .product(product)
                    .quantity(cartItem.getQuantity())
                    .unitPrice(cartItem.getUnitPrice())
                    .build();
            details.add(detail);
        }

        order.setOrderDetails(details);
        return orderRepository.save(order);
    }

    public List<Order> findByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public Order findById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
}
