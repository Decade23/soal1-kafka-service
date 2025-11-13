package dedi.ifglife.soal1.model;

public class OrderEvent {

    public String orderId;
    public String customerId;
    public int quantity;
    public double unitPrice;

    public OrderEvent() {}

    public OrderEvent(String orderId, String customerId, int quantity, double unitPrice) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }
}
