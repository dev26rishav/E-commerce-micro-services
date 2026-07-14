package net.rishavdev.payment_service.service;


import net.rishavdev.common_lib.dto.order.OrderEvent;
import net.rishavdev.payment_service.dto.PaymentDto;
import net.rishavdev.payment_service.entity.Payment;
import net.rishavdev.payment_service.entity.PaymentStatus;

public interface PaymentService {
    void createPayment(OrderEvent orderEvent);
    PaymentDto getPaymentByOrderId(String orderId);
    void updateStatusPayment(String orderId, PaymentStatus status);
    void refundPayment(String orderId);
}
