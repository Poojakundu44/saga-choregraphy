package org.example.saga;

import org.springframework.data.jpa.repository.JpaRepository;


public interface SagaStateRepository extends JpaRepository<SagaState ,Long> {
    SagaState findByOrderId(String OrderId);
}
