package demo.api;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

// https://www.baeldung.com/resteasy-client-tutorial
// http://localhost:8080/server-1.0-SNAPSHOT/api/pojo
// http://localhost:8080/server-1.0-SNAPSHOT/api/pojo/1
@Path("pojo")
public interface PojoResource {

    @GET
    @Produces({MediaType.APPLICATION_JSON})
    List<Pojo> findAll();

    @GET
    @Path("/{id}")
    @Produces({MediaType.APPLICATION_JSON})
    Pojo findById(@PathParam("id") Integer id);

    @POST
    @Path("/new")
    @Consumes({MediaType.APPLICATION_JSON})
    void create(Pojo pojo);

    @PUT
    @Path("/update")
    @Consumes({MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_JSON})
    Pojo update(Pojo pojo);

    @DELETE
    @Path("remove")
    void delete(@QueryParam("id") Integer id);
}
