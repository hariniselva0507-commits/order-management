package com.robtech.order.application;
import com.robtech.order.domain.Order; import com.robtech.order.port.in.CreateOrderUseCase; import com.robtech.order.port.out.*; import java.time.LocalDateTime;
public class OrderService implements CreateOrderUseCase {
 private final OrderRepository repository; private final NotificationPort notification; private final TimeProvider timeProvider;
 public OrderService(OrderRepository r,NotificationPort n,TimeProvider t){repository=r;notification=n;timeProvider=t;}
 public void createOrder(String id){Order order=new Order(id);repository.save(order);notification.sendOrderCreatedNotification(id);LocalDateTime created=timeProvider.now();System.out.println("Created at: "+created);}
}