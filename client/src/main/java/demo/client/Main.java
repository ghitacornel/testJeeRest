package demo.client;

import demo.api.Pojo;
import demo.api.PojoCreateRequest;
import demo.api.PojoResource;

public class Main {


    public static void main(String[] args) {

        PojoResource resource = ServiceLocator.getPojoResource();

        System.out.println("==================initial");
        System.out.println("all=" + resource.findAll());
        System.out.println("1=" + resource.findById(1));
        System.out.println("2=" + resource.findById(2));
        System.out.println("==================initial");
        System.out.println("==================create");
        resource.create(PojoCreateRequest.builder().id(3).name("ccc").build());
        System.out.println("all=" + resource.findAll());
        System.out.println("1=" + resource.findById(1));
        System.out.println("2=" + resource.findById(2));
        System.out.println("3=" + resource.findById(3));
        System.out.println("==================create");
        System.out.println("==================update");
        resource.update(Pojo.builder().id(3).name("ddd").build());
        System.out.println("all=" + resource.findAll());
        System.out.println("1=" + resource.findById(1));
        System.out.println("2=" + resource.findById(2));
        System.out.println("3=" + resource.findById(3));
        System.out.println("==================update");
        System.out.println("==================delete");
        resource.delete(3);
        System.out.println("all=" + resource.findAll());
        System.out.println("1=" + resource.findById(1));
        System.out.println("2=" + resource.findById(2));
        System.out.println("3=" + resource.findById(3));
        System.out.println("==================delete");
    }
}
