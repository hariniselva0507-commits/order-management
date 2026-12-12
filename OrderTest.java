package com.robtech.order;
import com.robtech.order.domain.*; import com.robtech.order.domain.event.*; import org.junit.Test; import java.math.BigDecimal; import static org.junit.Assert.*;
public class OrderTest {
 @Test public void total(){Order o=new Order("1");o.addItem(new OrderItem("Laptop",2,new BigDecimal("10000")));o.addItem(new OrderItem("Mouse",1,new BigDecimal("500")));assertEquals(new BigDecimal("20500"),o.getTotalAmount());}
 @Test public void confirm(){Order o=new Order("2");o.addItem(new OrderItem("Book",1,new BigDecimal("10")));o.confirm();assertEquals(OrderStatus.CONFIRMED,o.getStatus());assertTrue(o.getEvents().get(0) instanceof OrderConfirmed);}
 @Test(expected=IllegalStateException.class) public void emptyConfirm(){new Order("3").confirm();}
 @Test(expected=IllegalArgumentException.class) public void badQuantity(){new OrderItem("Book",0,BigDecimal.ONE);}
 @Test(expected=IllegalStateException.class) public void cancelledCannotPay(){Order o=new Order("4");o.cancel();o.markAsPaid();}
 @Test(expected=IllegalStateException.class) public void paidCannotReturnDraft(){Order o=new Order("5");o.markAsPaid();o.changeStatus(OrderStatus.DRAFT);}
 @Test public void paymentEvent(){Order o=new Order("6");o.markAsPaid();assertTrue(o.getEvents().get(0) instanceof PaymentRecorded);}
 @Test public void cancelEvent(){Order o=new Order("7");o.cancel();assertTrue(o.getEvents().get(0) instanceof OrderCancelled);}
}