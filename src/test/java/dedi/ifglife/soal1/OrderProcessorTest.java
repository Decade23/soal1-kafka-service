package dedi.ifglife.soal1;

import dedi.ifglife.soal1.model.OrderEvent;
import dedi.ifglife.soal1.model.ProcessedOrderEntity;
import dedi.ifglife.soal1.repository.ProcessedOrderRepository;
import dedi.ifglife.soal1.service.OrderProcessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class OrderProcessorTest {

    @Inject
    OrderProcessor processor;

    @Inject
    ProcessedOrderRepository repository;

    @Inject
    ObjectMapper mapper;

    @Test
    void testOrderProcessing() throws Exception {
        OrderEvent event = new OrderEvent("ORD-1", "CUST-1", 2, 100.0);
        String json = mapper.writeValueAsString(event);

        String out = processor.process(json);
        assertNotNull(out);

        ProcessedOrderEntity persisted =
                repository.find("orderId", "ORD-1").firstResult();
        assertNotNull(persisted);
        assertEquals(200.0, persisted.totalPrice);
        assertEquals("PROCESSED", persisted.status);
    }
}
