# API Endpoints

POST endpoint: `localhost:8080/api/user`  
Request Payload:
```
{  
"name" : "Lokesh Mittal",  
"mobileNumber" : "12312312312",  
"city" : "Noida"  
}
```
Output:
```
{
    "userId": null,
    "user": {
        "id": 2,
        "name": "Test Mittal",
        "mobileNumber": "12312312312",
        "city": "Noida"
    },
    "userList": null,
    "responseMessage": "User Saved Successfully."
}
```

GET endpoint: `localhost:8080/api/user/1`   
Output:
```
{
    "userId": null,
    "user": {
        "id": 1,
        "name": "Test Mittal",
        "mobileNumber": "12312312312",
        "city": "Noida"
    },
    "userList": null,
    "responseMessage": "User Found Successfully."
}
```

GET endpoint: `localhost:8080/api/user`   
Output:
```
{
    "userId": null,
    "user": null,
    "userList": [
        {
            "id": 1,
            "name": "Test Mittal",
            "mobileNumber": "12312312312",
            "city": "Noida"
        }
    ],
    "responseMessage": "Users Found Successfully."
}
```

PUT endpoint: `localhost:8080/api/user/1`  
Request Payload:
```
{  
"name" : "Test Mittal",  
"mobileNumber" : "789789789",  
"city" : "New Delhi"  
}
```
Output:
```
{
    "userId": null,
    "user": {
        "id": 1,
        "name": "Test Mittal",
        "mobileNumber": "789789789",
        "city": "New Delhi"
    },
    "userList": null,
    "responseMessage": "User Updated Successfully."
}
```

DELETE endpoint: `localhost:8080/api/user/1`   
Output:
```
{
    "userId": 1,
    "user": null,
    "userList": null,
    "responseMessage": "User Deleted Successfully."
}
```

# H2 database

Url `localhost:8080/h2-console`  
Jdbc Url `jdbc:h2:mem:test_db`  
username `sa`  
password `sa`  

# @OneToOne mapping

POST endpoint: `localhost:8080/api/user`   
Request Payload:
```
{
    "name" : "Test Mittal",
    "mobileNumber" : "12312312312",
    "city" : "Noida",
    "skill" : {
        "name" : "Java"
    }
}
```

# @OneToMany / @ManyToOne mapping
POST endpoint: `localhost:8080/api/user`   
Request Payload:
```
{
    "name" : "Test Mittal",
    "mobileNumber" : "12312312312",
    "city" : "Noida",
    "skillList" : [
        {
            "name" : "Java"
        },
        {
            "name" : "AWS"
        }
    ]
}
```
