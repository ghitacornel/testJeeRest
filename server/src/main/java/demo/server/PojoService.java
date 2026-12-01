package demo.server;

import java.util.ArrayList;
import java.util.List;

import demo.api.Pojo;
import demo.api.PojoResource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;

@ApplicationScoped
public class PojoService implements PojoResource {

    private final List<Pojo> pojos = new ArrayList<>();

    {
        pojos.add(Pojo.builder().id(1).name("aaa").build());
        pojos.add(Pojo.builder().id(2).name("bbb").build());
    }

    @Override
    public List<Pojo> findAll() {
        return pojos;
    }

    @Override
    public Pojo findById(@PathParam("id") Integer id) {
        return pojos.stream().filter(pojo -> pojo.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public void create(Pojo pojo) {
        pojos.add(pojo);
    }

    @Override
    public Pojo update(Pojo pojo) {
        return pojo;
    }

    @Override
    public void delete(@QueryParam("id") Integer id) {
        pojos.removeIf(pojo -> pojo.getId().equals(id));
    }

}