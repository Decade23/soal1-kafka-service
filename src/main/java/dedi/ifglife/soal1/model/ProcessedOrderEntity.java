package dedi.ifglife.soal1.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

@Entity
public class ProcessedOrderEntity extends PanacheEntity {
    public String orderId;
    public String customerId;
    public int quantity;
    public double unitPrice;
    public double totalPrice;
    public String status;
}
