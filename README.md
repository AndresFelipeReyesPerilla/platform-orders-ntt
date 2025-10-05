# platform-orders-ntt
Project to management orders to ask products for client or user

To run the project to need access to the folder platform-orders-ntt 
inside this folder you can run the project with maven installed globally:

mvn spring-boot:run

Once time yo run the project to should access to this url on browser to see swagger documentation to interact with endpoints to realise orders
http://localhost:8080/swagger-ui/index.html#/

For create user Admin to allow access to all endpoint you need create user with role ADMIN

In this endpoint with method POST
http://localhost:8080/usuarios

USER Objetct example: 
{
  "id": 0,
  "nombre": "Felipe",
  "email": "reyesperillafelipe@gmail.com",
  "password": "123321",
  "roles": [
    "ADMIN",
    "client"
  ]
}

To login and generate token jwt to interact with also endpoints
http://localhost:8080/login
{
  "email": "reyesperillafelipe@gmail.com",
  "password": "123321"
}

For example to autorize and allow consult productos you need this endpoint:

http://localhost:8080/productos?page=0&size=2
you need Header: Authorization with value: Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJyZXllc3BlcmlsbGFmZWxpcGVAZ21haWwuY29tIiwicm9sZXMiOiJjbGllbnQsQURNSU4sVVNFUiIsImlhdCI6MTc1OTY3ODc3MCwiZXhwIjoxNzU5NjgyMzcwfQ.bWic-BcEB09AeQWO_E7Ujrfs1N_l7vLGmRxzWRf7kIo

with the token generated with endpoint login to allow consult data