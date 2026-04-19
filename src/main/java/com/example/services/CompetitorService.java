package com.example.services;

import com.example.PersistenceManager;
import com.example.models.Competitor;
import com.example.models.CompetitorDTO;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.persistence.EntityManager;
import javax.persistence.Query;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Consumes;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/competitors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CompetitorService {

    private EntityManager entityManager;

    @PostConstruct
    public void init() {
        entityManager = PersistenceManager.getInstance()
                .getEntityManagerFactory()
                .createEntityManager();
    }

    @GET
    @Path("/get")
    public Response getAll() {
        Query q = entityManager.createQuery(
                "SELECT c FROM Competitor c"
        );

        List<Competitor> competitors = q.getResultList();

        return Response.ok(competitors).build();
    }

    @POST
    @Path("/add")
    public Response add(CompetitorDTO dto) {

        Competitor competitor = new Competitor();

        competitor.setName(dto.getName());
        competitor.setSurname(dto.getSurname());
        competitor.setAge(dto.getAge());
        competitor.setTelephone(dto.getTelephone());
        competitor.setCellphone(dto.getCellphone());
        competitor.setAddress(dto.getAddress());
        competitor.setCity(dto.getCity());
        competitor.setCountry(dto.getCountry());
        competitor.setPassword("1234");
        competitor.setWinner(false);

        entityManager.getTransaction().begin();
        entityManager.persist(competitor);
        entityManager.getTransaction().commit();

        return Response.ok(competitor).build();
    }

    @POST
    @Path("/login")
    public Response login(CompetitorDTO dto) {

        Query q = entityManager.createQuery(
                "SELECT c FROM Competitor c "
                + "WHERE c.address = :correo "
                + "AND c.password = :pass"
        );

        q.setParameter("correo", dto.getAddress());
        q.setParameter("pass", dto.getPassword());

        List<Competitor> result = q.getResultList();

        if (result.isEmpty()) {
            return Response.status(401)
                    .entity("Datos incorrectos")
                    .build();
        }

        return Response.ok(result.get(0)).build();
    }
}