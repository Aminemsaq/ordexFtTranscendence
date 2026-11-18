
package com.ordex.backend.kitchen.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordex.backend.common.enums.OrderStatus;
import com.ordex.backend.common.repository.OrderRepository;
import com.ordex.backend.kitchen.api.dto.ItemDto;
import com.ordex.backend.kitchen.api.dto.OrderDto;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("/api/kitchen")
@RequiredArgsConstructor 
public class KitchenController {

  private final OrderRepository orderRepository;


  @GetMapping("/orders/new")
  @Transactional(readOnly = true)
  public ResponseEntity<List<OrderDto>> getOrders(@AuthenticationPrincipal Long userId) {

    List<OrderDto> orders = orderRepository.findAll()
      .stream()
      .filter(order -> order.getStatus() == OrderStatus.IDLE)
      .map(order -> new OrderDto(
        order.getId(),
        order.getType(),
        order.getStatus(),
        order.getItems().stream().map(item -> new ItemDto(
            item.getProduct().getTitle(),
            item.getQuantity(),
            item.getNote(),
            item.getSupplements().stream().map(supp -> new String(
                supp.getSupplementProduct().getSupplement().getTitle())
              ).toList())
            ).toList())
      ).toList();


    // System.out.println(">>>>>[ " + orders + " ]<<<<<" + userId);
    return ResponseEntity.ok(orders);
  }

  @GetMapping("/orders/accepted")
  @Transactional(readOnly = true)
  public ResponseEntity<List<OrderDto>> getAcceptedOrders(@AuthenticationPrincipal Long userId) {

    List<OrderDto> orders = orderRepository.findAll()
      .stream()
      .filter(order ->
          order.getChefAccount() != null &&
          order.getChefAccount().getId() == userId &&
          order.getStatus() == OrderStatus.PREPARING)
      .map(order -> new OrderDto(
        order.getId(),
        order.getType(),
        order.getStatus(),
        order.getItems().stream().map(item -> new ItemDto(
            item.getProduct().getTitle(),
            item.getQuantity(),
            item.getNote(),
            item.getSupplements().stream().map(supp -> new String(
                supp.getSupplementProduct().getSupplement().getTitle())
              ).toList())
            ).toList())
      ).toList();

    return ResponseEntity.ok(orders);
  }

  @GetMapping("/orders/finished")
  @Transactional(readOnly = true)
  public ResponseEntity<List<OrderDto>> getFinishedOrders(@AuthenticationPrincipal Long userId) {
    
    List<OrderDto> orders = orderRepository.findAll()
      .stream()
      .filter(order ->
          order.getChefAccount() != null &&
          order.getChefAccount().getId() == userId &&
          order.getStatus() == OrderStatus.PREPARED)
      .map(order -> new OrderDto(
        order.getId(),
        order.getType(),
        order.getStatus(),
        order.getItems().stream().map(item -> new ItemDto(
            item.getProduct().getTitle(),
            item.getQuantity(),
            item.getNote(),
            item.getSupplements().stream().map(supp -> new String(
                supp.getSupplementProduct().getSupplement().getTitle())
              ).toList())
            ).toList())
      ).toList();

    return ResponseEntity.ok(orders);
  }
//   @PatchMapping("/orders/accept/")
//   public ResponseEntity<OrderDto> changeOrderStatus(@AuthenticationPrincipal Long userId,@RequestBody UpdateOrderStatusDto request) {
//     // Update order status
//     Order order = orderRepository.findById(userId).orElse(null);

    
//     // return ResponseEntity.ok(orderService.changeOrderStatus(
//     //     userId, id, request.status()
//     // ));
// }
}
 
