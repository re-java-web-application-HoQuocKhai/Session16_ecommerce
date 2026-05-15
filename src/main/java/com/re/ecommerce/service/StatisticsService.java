package com.re.ecommerce.service;

import com.re.ecommerce.dto.TopProductDTO;
import com.re.ecommerce.repository.OrderDetailRepository;
import com.re.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StatisticsService {

    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public BigDecimal getTotalRevenue() {
        return orderRepository.getTotalRevenue();
    }

    public List<TopProductDTO> getTop5BestSellingProducts() {
        return orderDetailRepository.findTop5BestSellingProducts().stream()
                .map(row -> new TopProductDTO(
                        ((Number) row[0]).longValue(),
                        (String) row[1],
                        (String) row[2],
                        ((Number) row[3]).longValue()
                ))
                .collect(Collectors.toList());
    }
}
