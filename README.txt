This is a read me file.

cloudServer - This microservice is for service registry - 8761
//   microserviceAPI - This service has method for load balancing and acts as entry point for any microservice running with one or many instances same or different - port - 8019 - can use with parameters microservice name and id parameter to test one kind of request. //
APIGatewayServer is to be used for load balancing. - 8099
employeedb - This service receives the request from employeedb_1 with headers such a sBasic Authorization - port - 8092
employeedb_1 - This microservice has a method with call -> /employee/ss -> for saving a file through employeedb microservice - port - 8082

Before running the both the service "employeedb_1" has to be placed in a different folder and changed to "employeedb" and then run it.

redis is to be used with mysql database named "employee_directory" with "employee_info" table with "first_name", "last_name" and "email" as columns.

send the request to 8099 port with "/api/orders" and parameters "microservice:EMPLOYEEDB"

create post mapping with 8082 or 8092 ports with "/employees" and "Employee" class as body parameter.

then call the method from API gateway port for retreiving employee data 8099 port with "/api/orders" and parameters "microservice:EMPLOYEEDB" and "id:_" after t see the results and the console fr the status.
