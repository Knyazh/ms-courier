package com.example.mscourier.consumer;

import com.example.mscourier.events.OrderAssignedEvent;
import com.example.mscourier.events.OrderDeliveredEvent;
import com.example.mscourier.service.CourierService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import static com.example.mscourier.config.RabbitMQConfig.ORDER_ASSIGNED_COURIER_QUEUE;
import static com.example.mscourier.config.RabbitMQConfig.ORDER_DELIVERED_QUEUE;

@Slf4j
@Component
@RequiredArgsConstructor
public class CourierConsumer {

    private final CourierService courierService;

    @RabbitListener(queues = ORDER_ASSIGNED_COURIER_QUEUE)
    public void handleOrderAssigned(OrderAssignedEvent event) {

        try {

            courierService.markCourierBusy(
                    event.getCourierId()
            );

            log.info(
                    "Courier {} marked BUSY",
                    event.getCourierId()
            );

        } catch (Exception e) {

            log.error(
                    "Error processing assigned event",
                    e
            );
        }
    }

    @RabbitListener(queues = ORDER_DELIVERED_QUEUE)
    public void handleOrderDelivered(OrderDeliveredEvent event) {

        try {

            courierService.markCourierFree(
                    event.getCourierId()
            );

            log.info(
                    "Courier {} marked FREE",
                    event.getCourierId()
            );

        } catch (Exception e) {

            log.error(
                    "Error processing delivered event",
                    e
            );
        }
    }
}
