package com.vibecoding.shop.domain.order.application;

import com.vibecoding.shop.domain.order.dto.OrderResponse;
import com.vibecoding.shop.domain.order.dto.OrderSummaryDto;
import com.vibecoding.shop.domain.order.port.in.GetOrderUseCase;
import com.vibecoding.shop.domain.order.port.out.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** PART 3.6 — CQRS: 읽기 전용 Use Case 구현 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GetOrderService implements GetOrderUseCase {

    private final OrderRepository orderRepository;

    @Override
    public OrderResponse getOrder(Long orderId, Long memberId) {
        var order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("주문을 찾을 수 없습니다."));
        if (!order.getMemberId().equals(memberId)) {
            throw new IllegalStateException("본인의 주문만 조회할 수 있습니다.");
        }
        return OrderResponse.from(order);
    }

    @Override
    public Page<OrderSummaryDto> getMyOrders(Long memberId, Pageable pageable) {
        return orderRepository.findByMemberId(memberId, pageable);
    }
}
