package dedi.ifglife.soal1.resource;

import dedi.ifglife.soal1.model.ProcessedOrderEntity;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/orders")
public class OrderResource {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<ProcessedOrderEntity> list() {
        PanacheQuery<ProcessedOrderEntity> query = ProcessedOrderEntity.findAll();
        return query.list();
    }
}
