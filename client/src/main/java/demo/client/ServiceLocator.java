package demo.client;

import demo.api.PojoResource;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.UriBuilder;
import org.jboss.resteasy.client.jaxrs.ResteasyClient;
import org.jboss.resteasy.client.jaxrs.ResteasyWebTarget;

public class ServiceLocator {

    private static final UriBuilder FULL_PATH = UriBuilder.fromPath("http://localhost:8080/server-1.0-SNAPSHOT/api");

    private static final ResteasyClient client = (ResteasyClient) ClientBuilder.newClient();
    private static final ResteasyWebTarget target = client.target(FULL_PATH);
    private static final PojoResource proxy = target.proxy(PojoResource.class);

    public static PojoResource getPojoResource() {
        return proxy;
    }
}
