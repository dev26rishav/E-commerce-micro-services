package net.rishavdev.order_service.service.state;

import net.rishavdev.order_service.entity.Order;

public interface OrderState {
    void handleStateChange(Order order);
}
