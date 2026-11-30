package com.ex.ResponseSummary;

import com.ex.DTO.OrderResponse;

import java.util.List;

public class CartItemSummary {

    private Integer OrderId;
    private List<OrderResponse> cartItem;
    private  double totalAmount;

    public CartItemSummary(){

    }


    public CartItemSummary(Integer orderId, List<OrderResponse> cartItem, double totalAmount) {
        OrderId = orderId;
        this.cartItem = cartItem;
        this.totalAmount = totalAmount;
    }

    public Integer getOrderId() {
        return OrderId;
    }

    public void setOrderId(Integer orderId) {
        OrderId = orderId;
    }

    public List<OrderResponse> getCartItem() {
        return cartItem;
    }

    public void setCartItem(List<OrderResponse> cartItem) {
        this.cartItem = cartItem;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
