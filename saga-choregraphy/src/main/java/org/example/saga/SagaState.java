package org.example.saga;

import jakarta.persistence.*;
import org.apache.kafka.common.protocol.types.Field;

@Table
@Entity(name = "saga_state")
public class SagaState {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String orderId;
    private String status;

    public SagaState(long id, String orderId, String status) {
        this.id = id;
        this.orderId = orderId;
        this.status = status;
    }

    public SagaState(String orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
