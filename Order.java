package com.robtech.order.domain;
import com.robtech.order.domain.event.*; import java.math.BigDecimal; import java.time.Instant; import java.util.*;
public class Order {
 private final String orderId; private final List<OrderItem> items=new ArrayList<>(); private final List<Object> events=new ArrayList<>(); private OrderStatus status=OrderStatus.DRAFT;
 public Order(String id){if(id==null||id.isBlank())throw new IllegalArgumentException("Order ID required");orderId=id;}
 public void addItem(OrderItem item){if(status!=OrderStatus.DRAFT)throw new IllegalStateException("Items can be added only in DRAFT");items.add(Objects.requireNonNull(item));}
 public void confirm(){if(status!=OrderStatus.DRAFT)throw new IllegalStateException("Only DRAFT can be confirmed");if(items.isEmpty())throw new IllegalStateException("Order must contain an item");status=OrderStatus.CONFIRMED;events.add(new OrderConfirmed(orderId,Instant.now()));}
 public void markAsPaid(){if(status==OrderStatus.CANCELLED)throw new IllegalStateException("Cancelled order cannot be paid");if(status==OrderStatus.PAID)throw new IllegalStateException("Already paid");status=OrderStatus.PAID;events.add(new PaymentRecorded(orderId,getTotalAmount(),Instant.now()));}
 public void cancel(){if(status==OrderStatus.PAID)throw new IllegalStateException("Paid order cannot be cancelled");if(status==OrderStatus.CANCELLED)throw new IllegalStateException("Already cancelled");status=OrderStatus.CANCELLED;events.add(new OrderCancelled(orderId,Instant.now()));}
 public void changeStatus(OrderStatus next){Objects.requireNonNull(next);if(status==OrderStatus.PAID&&next==OrderStatus.DRAFT)throw new IllegalStateException("Paid order cannot return to DRAFT");switch(next){case CONFIRMED->confirm();case PAID->markAsPaid();case CANCELLED->cancel();case DRAFT->{if(status!=OrderStatus.DRAFT)throw new IllegalStateException("Invalid transition to DRAFT");}}}
 public BigDecimal getTotalAmount(){return items.stream().map(OrderItem::getSubtotal).reduce(BigDecimal.ZERO,BigDecimal::add);}
 public String getOrderId(){return orderId;} public OrderStatus getStatus(){return status;} public List<OrderItem> getItems(){return Collections.unmodifiableList(items);} public List<Object> getEvents(){return Collections.unmodifiableList(events);}
}