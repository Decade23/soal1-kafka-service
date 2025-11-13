package dedi.ifglife.soal1.service;

import dedi.ifglife.soal1.model.OrderEvent;
import dedi.ifglife.soal1.model.ProcessedOrderEntity;
import dedi.ifglife.soal1.repository.ProcessedOrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.smallrye.reactive.messaging.annotations.Blocking;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.reactive.messaging.Incoming;
import org.eclipse.microprofile.reactive.messaging.Outgoing;

@ApplicationScoped
public class OrderProcessor {
    @Inject
    ProcessedOrderRepository repository;

    @Inject
    ObjectMapper objectMapper;

    @Incoming("orders-in")
    @Outgoing("orders-out")
    @Blocking
    public String process(String message) throws Exception {

        OrderEvent event = objectMapper.readValue(message, OrderEvent.class);

        double total = event.quantity * event.unitPrice;

        ProcessedOrderEntity entity = new ProcessedOrderEntity();
        entity.orderId = event.orderId;
        entity.customerId = event.customerId;
        entity.quantity = event.quantity;
        entity.unitPrice = event.unitPrice;
        entity.totalPrice = total;
        entity.status = "PROCESSED";

        repository.persist(entity);

        return objectMapper.writeValueAsString(entity);
    }
}
