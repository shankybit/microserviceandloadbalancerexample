This is a read me file.

cloudServer - THis microservice is for service registry
microserviceAPI - This service has method for load balancing and acts as entry point for any microservice running with one or many instances same or different.
employeedb - This service receives the request from employeedb_1 with headers such a sBasic Authorization
employeedb_1 - This microservice has a method with call -> /employee/ss -> for saving a file through employeedb microservice

Before running the both the service "employeedb_1" has to be placed in a different folder and changed to "employeedb" and then run it.
