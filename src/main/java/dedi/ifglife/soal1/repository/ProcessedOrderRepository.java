package dedi.ifglife.soal1.repository;

import dedi.ifglife.soal1.model.ProcessedOrderEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProcessedOrderRepository implements PanacheRepository<ProcessedOrderEntity> {
}
