package com.robtech.order.domain;
import java.math.BigDecimal;
public final class OrderItem {
 private final String productName; private final int quantity; private final BigDecimal unitPrice;
 public OrderItem(String name,int quantity,BigDecimal price){
  if(name==null||name.isBlank())throw new IllegalArgumentException("Product name is required");
  if(quantity<=0)throw new IllegalArgumentException("Quantity must be positive");
  if(price==null||price.signum()<0)throw new IllegalArgumentException("Invalid unit price");
  this.productName=name;this.quantity=quantity;this.unitPrice=price;
 }
 public String getProductName(){return productName;} public int getQuantity(){return quantity;}
 public BigDecimal getUnitPrice(){return unitPrice;}
 public BigDecimal getSubtotal(){return unitPrice.multiply(BigDecimal.valueOf(quantity));}
}