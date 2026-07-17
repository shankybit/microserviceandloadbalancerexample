package com.APIgateway.microserviceAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.net.URI;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api")
public class ControllerClass {


    private final DiscoveryClient discoveryClient;
    private final RestTemplate restTemplate = new RestTemplate();
    private static ThreadLocal<Integer> instancees = new ThreadLocal<>();
    private static AtomicInteger newAtomicIntegerOne = new AtomicInteger(0);
    private static AtomicInteger newAtomicIntegerTwo = new AtomicInteger(0);


    @Autowired
    public ControllerClass(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

//    public void writeEntityToResponse(ResponseEntity<String> responseEntity, HttpServletResponse servletResponse) throws IOException {
//        // 1. Copy the HTTP Status Code
//        servletResponse.setStatus(responseEntity.getStatusCode().value());
//
//        // 2. Copy the HTTP Headers
//        responseEntity.getHeaders().forEach((headerName, headerValues) -> {
//            for (String value : headerValues) {
//                servletResponse.addHeader(headerName, value);
//            }
//        });
//
//        // 3. Write the Body content
//        if (responseEntity.getBody() != null) {
//            servletResponse.getWriter().write(responseEntity.getBody());
//            servletResponse.getWriter().flush();
//        }
//    }

    @GetMapping("/numbercount")
    public void numberCount(){
        System.out.println(newAtomicIntegerTwo.get());
    }

    @GetMapping("/incrementvalue")
    public void numberIncrement(){
        newAtomicIntegerTwo.incrementAndGet();
    }

    @GetMapping("/orders")
    public ResponseEntity<?> processOrders(@RequestParam("microservice") String name, @RequestParam("id") int idee){

        newAtomicIntegerTwo.incrementAndGet();

        List<ServiceInstance> instances = discoveryClient.getInstances(name);
        DummyObject dummyObject = new DummyObject("Dummy", 0011);
//        if (instances.isEmpty()){
//            return HttpResponse.ResponseInfo
//        }

        HttpHeaders headers = new HttpHeaders();
        headers.setBasicAuth("susan", "james123");
//        headers.add("Content-Type", "application/json");

        HttpEntity httpEntity = new HttpEntity(headers);

        ListIterator<ServiceInstance> listiterator = instances.listIterator();

        AtomicInteger atomicInteger = new AtomicInteger(0);

        int counter = 0;

        int x = newAtomicIntegerTwo.get() % newAtomicIntegerOne.get();

        ServiceInstance instanzee = instances.get(x);

        ResponseEntity<?> entityResponse = restTemplate.exchange(instanzee.getUri().toString() + "/api/employees/" + idee,
                HttpMethod.GET,
                httpEntity,
                Employee.class);

        return new ResponseEntity<>(entityResponse.getBody(),HttpStatus.OK);

    }

    @GetMapping("/instancesize")
    public int getInstanceSizeUpdate(@RequestParam String name){
        List<ServiceInstance> listIteratorInstances = discoveryClient.getInstances(name);
        AtomicInteger newAtomicInteger = new AtomicInteger(0);
        int x = 0;

        ListIterator<ServiceInstance> instanceListIterator = listIteratorInstances.listIterator();

        while (instanceListIterator.hasNext()){
            x = newAtomicInteger.incrementAndGet();
        }
        newAtomicIntegerOne.set(x);
        return x;
    }

}
