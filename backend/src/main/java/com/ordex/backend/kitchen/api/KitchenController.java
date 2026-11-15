package com.ordex.backend.kitchen.api;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ordex.backend.common.entity.Order;
import com.ordex.backend.common.enums.OrderStatus;
import com.ordex.backend.common.repository.OrderRepository;
import com.ordex.backend.kitchen.api.dto.ItemDto;
import com.ordex.backend.kitchen.api.dto.OrderDto;
import com.ordex.backend.kitchen.api.dto.SupplementDto;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/api/kitchen")
@RequiredArgsConstructor 
public class KitchenController {

  private final OrderRepository orderRepository;

  // @GetMapping("/orders")
  // public ResponseEntity<?> getMethodName(@AuthenticationPrincipal Long userId) {
  //     System.out.println("User id " + userId);
  //     return ResponseEntity.noContent().build();
  // }

  @GetMapping("/orders")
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
            item.getSupplements().stream().map(supp -> new SupplementDto(
                supp.getSupplementProduct().getSupplement().getTitle())
              ).toList())
            ).toList())
      ).toList();


    System.out.println(">>>>>[ " + orders + " ]<<<<<");
    return ResponseEntity.ok(orders);
  }

  // @PatchMapping("/orders/{id}")
  // public ResponseEntity<OrderDto> changeOrderStatus(@AuthenticationPrincipal Long userId, @RequestParam Integer id, @RequestBody OrderDto){

  // }


//   @PatchMapping("/orders/{id}")
//   public ResponseEntity<OrderDto> changeOrderStatus(@AuthenticationPrincipal Long userId, @PathVariable Long id,@RequestBody UpdateOrderStatusDto request) {
//     // Update order status
//     Order order = orderRepository.findById(id).orElse(null);

    
//     // return ResponseEntity.ok(orderService.changeOrderStatus(
//     //     userId, id, request.status()
//     // ));
// }

}

// import java.util.List;

// @RestController
// @RequestMapping("/api/kitchen")
// @RequiredArgsConstructor
// public class KitchenController {

//     private final OrderRepository orderRepository;

//     @GetMapping("/orders")
//     public ResponseEntity<List<OrderResponse>> getOrders(
//             @AuthenticationPrincipal Long userId) {

//         List<OrderResponse> orders = orderRepository.findAll()
//             .stream()
//             .map(order -> new OrderResponse(
//                 order.getId(),
//                 order.getOrderType().name(),
//                 order.getItems().stream()
//                     .map(item -> new ItemResponse(
//                         item.getName(),
//                         item.getQuantity(),
//                         item.getNote()
//                     ))
//                     .toList(),
//                 order.getStatus().name()
//             ))
//             .toList();

//         return ResponseEntity.ok(orders);
//     }
// }