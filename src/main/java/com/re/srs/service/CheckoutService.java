package com.re.srs.service;

import com.re.srs.dto.CartItem;
import com.re.srs.model.Order;
import com.re.srs.model.OrderDetail;
import com.re.srs.model.Product;
import com.re.srs.repository.OrderRepository;
import com.re.srs.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CheckoutService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public void checkout(
            Map<Long, CartItem> cart,
            String customerName,
            String phone,
            String address
    ) throws Exception {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setPhone(phone);
        order.setAddress(address);

        BigDecimal total = BigDecimal.ZERO;
        List<OrderDetail> details = new ArrayList<>();

        for (CartItem item : cart.values()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));

            if (product.getStock() < item.getQuantity()) {
                throw new Exception(
                        "Sản phẩm " + product.getName() + " không đủ số lượng"
                );
            }

            product.setStock(product.getStock() - item.getQuantity());

            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(product.getPrice());

            details.add(detail);

            total = total.add(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }

        order.setTotalAmount(total);
        order.setOrderDetails(details);

        orderRepository.save(order);
    }
}