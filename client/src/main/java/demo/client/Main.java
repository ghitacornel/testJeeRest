package demo.client;

import demo.api.PojoResource;

public class Main {


    public static void main(String[] args) {

        PojoResource resource = ServiceLocator.getPojoResource();

        System.out.println(resource.findAll());
    }
}
