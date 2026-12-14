package com.springgateway.APIGatewayServer.controller;

//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;

import com.springgateway.APIGatewayServer.entity.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.DefaultUriBuilderFactory;

//import redis.clients.jedis.JedisPooled;
//import redis.clients.jedis.StreamEntryID;
//import redis.clients.jedis.params.XAddParams;
//import redis.clients.jedis.params.XReadGroupParams;
//import redis.clients.jedis.resps.StreamEntry;

//import java.net.http.HttpHeaders;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ControllerClass {


    private static final Logger log = LoggerFactory.getLogger(ControllerClass.class);
    private final DiscoveryClient discoveryClient;
    private RestClient restTemplate;
//    private static ThreadLocal<Integer> instancees = new ThreadLocal<>();
//    private AtomicInteger newAtomicIntegerOne = new AtomicInteger(0);
//    private AtomicInteger newAtomicIntegerTwo = new AtomicInteger(0);
    private RedisTemplate<String, Object> redisTemplate = new RedisTemplate<String, Object>();
    private RedisTemplate<String, String> redisTemplateString = new RedisTemplate<String, String>();
    private int numberOfServicesRunning;
    private int numberOfRequests;
    private List<ServiceInstance> listOfInstances = new ArrayList<>();


    @Autowired
    public ControllerClass(DiscoveryClient discoveryClient, RedisTemplate<String, Object> redisTemplate,
                           RestClient restTemplate, RedisTemplate<String, String> redisTemplateString) {

        this.discoveryClient = discoveryClient;
        this.redisTemplate = redisTemplate;
        this.redisTemplateString = redisTemplateString;
        this.restTemplate = restTemplate;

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

//    @GetMapping("/numbercount")
//    public void numberCount(){
//        System.out.println(newAtomicIntegerTwo.get());
//    }
//
//    @GetMapping("/incrementvalue")
//    public void numberIncrement(){
//        newAtomicIntegerTwo.incrementAndGet();
//    }


    @GetMapping("/orders")
    public ResponseEntity<?> processOrders(@RequestParam("microservice") String name, @RequestParam("id") int idee){
        int x = 0;
        if (redisTemplateString.hasKey("numberOfRequests")){
            x = Integer.parseInt((String) redisTemplateString.opsForValue().get("numberOfRequests"));
            numberOfRequests = x;
            numberOfRequests++;
            String numofreq = Integer.toString(numberOfRequests);
            redisTemplateString.opsForValue().set("numberOfRequests", numofreq);
        } else {
            numberOfRequests++;
            String numofreq = Integer.toString(numberOfRequests);
            redisTemplateString.opsForValue().set("numberOfRequests", numofreq);
        }

        List<ServiceInstance> listOfInstancess = discoveryClient.getInstances(name);
        if(redisTemplateString.hasKey("numberOfServicesRunning")){
//            String listofinst = (String) redisTemplateString.opsForValue().get("listOfInstances");
//            String[] arrayofString = listofinst.split(",");
            numberOfServicesRunning = Integer.parseInt((String) redisTemplateString.opsForValue().get("numberOfServicesRunning"));
        } else {
//            List<ServiceInstance> listOfInstancess = discoveryClient.getInstances(name);
            numberOfServicesRunning = listOfInstancess.size();
//            redisTemplate.opsForValue().set("listOfInstances", listOfInstances.toString());
            String integerInside = Integer.toString(numberOfServicesRunning);
            redisTemplateString.opsForValue().set("numberOfServicesRunning", integerInside);
        }

        String calledId = Integer.toString(idee);
        if(redisTemplate.hasKey(calledId)){
            Employee emplyee = (Employee) redisTemplate.opsForValue().get(calledId);
            System.out.println("From redis: " + idee);
            System.out.println(numberOfRequests);
//            System.out.println(instanzee.getUri().toString());
            return new ResponseEntity<>(emplyee, HttpStatus.OK);
        } else {
            HttpHeaders headers = new HttpHeaders();
            headers.setBasicAuth("susan", "james123");
//        headers.add("Content-Type", "application/json");

            HttpEntity httpEntity = new HttpEntity(headers);

//        ListIterator<ServiceInstance> listiterator = instances.listIterator();

            int hashing = numberOfRequests % numberOfServicesRunning;

            ServiceInstance instanzee = listOfInstancess.get(hashing);

            String baseurl = instanzee.getUri().toString();
            DefaultUriBuilderFactory factory = new DefaultUriBuilderFactory(baseurl);

            restTemplate = RestClient.builder().uriBuilderFactory(factory).build();

            ResponseEntity<Employee> entityResponse = restTemplate.get()
                    .uri("/api/employees/" + idee)
                    .accept(MediaType.APPLICATION_JSON)
                    .headers(header -> header.setBasicAuth("susan", "james123"))
//                    .exchange(instanzee.getUri().toString() + "/api/employees/" + idee,
                    .retrieve()
                    .toEntity(Employee.class);

            String ide = String.valueOf(idee);

            Employee emplyee = entityResponse.getBody();

            redisTemplate.opsForValue().set(ide, emplyee);
            System.out.println(numberOfRequests);
            System.out.println(instanzee.getUri().toString());

            return new ResponseEntity<>(emplyee,HttpStatus.OK);
        }

    }

//    @GetMapping("/instancesize")
//    public int getInstanceSizeUpdate(@RequestParam("microservice") String name){
//        List<ServiceInstance> listIteratorInstances = discoveryClient.getInstances(name);
//        AtomicInteger newAtomicInteger = new AtomicInteger(0);
//        int x = 0;
//
//        ListIterator<ServiceInstance> instanceListIterator = listIteratorInstances.listIterator();
//
//        while (instanceListIterator.hasNext()){
//            x = newAtomicInteger.incrementAndGet();
//        }
//        newAtomicIntegerOne.set(x);
//        return newAtomicInteger.get();
//    }

    @GetMapping("/instances")
    public int updateNumberOfInstances(@RequestParam("microservice") String name){

        int x = 0;
        if (redisTemplateString.hasKey("numberOfServicesRunning")){
            x =  Integer.parseInt((String) redisTemplateString.opsForValue().get("numberOfServicesRunning"));
            numberOfServicesRunning = x;
            System.out.println("Found in redis: " + x);
        } else {
            List<ServiceInstance> instancess = discoveryClient.getInstances(name);
            String str = Integer.toString(instancess.size());
            redisTemplateString.opsForValue().set("numberOfServicesRunning", str);
            numberOfServicesRunning = instancess.size();
            System.out.println("Caliberate and Retrieved from: " + instancess.size());
        }

        return numberOfServicesRunning;
    }

}
