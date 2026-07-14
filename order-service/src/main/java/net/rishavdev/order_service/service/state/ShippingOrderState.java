package net.rishavdev.order_service.service.state;

import net.rishavdev.order_service.entity.Order;
import net.rishavdev.order_service.entity.OrderStatus;

public class ShippingOrderState implements OrderState{

    @Override
    public void handleStateChange(Order order) {
        order.setStatus(OrderStatus.DELIVERED.getLabel());
    }
}
