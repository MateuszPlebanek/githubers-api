# Githubers API

A REST API built in Java with **JAX-RS (Jersey)** and secured with **JWT**.

This project allows users to:
- list Githubers
- get a Githuber by login
- track a new Githuber
- untrack a Githuber
- authenticate through a `/login` endpoint
- protect business endpoints with a JWT token

---

## Technologies Used

- Java
- Maven
- Tomcat 9
- JAX-RS
- Jersey
- JWT
- Jackson
- Eclipse

---

## Project Structure

```text
src/main/java/com/matpleb/githubersapi
├── config
│   └── RestApplication.java
├── model
│   ├── Credentials.java
│   └── Githuber.java
├── resource
│   ├── AuthenticatorEndpoint.java
│   ├── GithuberResource.java
│   └── PingResource.java
├── security
│   ├── JWTTokenNeeded.java
│   ├── JWTTokenNeededFilter.java
│   └── SimpleKeyGenerator.java
└── service
    └── GithuberService.java
    
```

## Configuration

The application is deployed on Tomcat 9

REST endpoints are exposed under:

`http://localhost:8080/githubers-api/api`

## Available Endpoints

1. Ping
- GET `/api/ping`

- Checks whether the API is running.

Example :

`curl -i http://localhost:8080/githubers-api/api/ping`

- Expected response

```text 
 HTTP/1.1 200
pong

```


2. Login
- POST `/api/login`
Returns a JWT token.

JSON body

```text
 JSON
      { 
        "login": "wilder",
		"password": "wcs12345
	  }
```
	  
Example :
 
```text

curl -i -X POST http://localhost:8080/githubers-api/api/login \
  -H "Content-Type: application/json" \
  -d '{"login":"wilder","password":"wcs12345"}'
  
```

Expected response
- 200 ok
- Authorization: Bearer <token> header

3. List Githubers
GET `/api/githubers`
without token
`curl -i http://localhost:8080/githubers-api/api/githubers`
Expected response:

```text
HTTP/1.1 401
Token manquant ou invalide
```
With token :

```text
curl - http://localhost:8080/githubers-api/api/githubers \
	-H "Authorization: Bearer YOUR_TOKEN"
```
Expected response :

```text
[
  {"id": 1, "login": "octocat"},
  {"id": 2, "login": "torvalds"}
]
```
4. Get One Githuber
GET `/api/githuber/{login}`

example :

```text
curl -i http://localhost:8080/githubers-api/api/githuber/octocat \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Expected response:

```text
JSON

{"id": 1, "login": "octocat"}
```
5. Track a Githuber
POST `/api/githuber/{login}`

example:

```text
curl -i -x POST http://localhost:8080/githubers-api/api/githuber/mateusz \
   -H "Authorization: Bearer YOUR_TOKEN"
```
Expected response :
- `201 Created`
- `Location` header
- created Githuber as JSON

Example:

```text
JSON
{"id": 3, "login": "mateusz"}
```
6. Untrack a Githuber
DELETE `/api/githuber/{id}`

example:

```text
curl -i -X DELETE http://localhost:8080/githubers-api/api/githuber/3 \
  -H "Authorization: Bearer YOUR_TOKEN"
```

Expected response:

`HTTP/1.1 204`

## Security
Business endpoints are protected with a JWT filter.

The token must be sent in the following header:
`Authorization: bearer YOUR_TOKEN`

Protected endpoints:
- GET /api/githuber/{login}
- GET /api/githuber/{login}
- POST /api/githuber/{login}
- DELETE /api/gitbuber/{id}

The /api/login endpoint remains public so users can authenticate first

## Main Dependencies

This project uses:
- javax.ws.rs-api
- jersey-container-servlet
- jersey-hk2
- jersey-media-json-jackson
- jjwt
- jackson-core
- jackson-databind
- jackson-annotations

## How to Run the Project
1. import the Maven project into Eclipse
2. check the `pom.xml`
3. make sure Tomcat 9 is properly configured
4. start the Tomcat server
5. test endpoints with `curl` or Postman Desktop

## Final Result
This project provides:
- a working REST API
- JWT authentication
- secured protected routes
- JSON support with Jackson
- tested endpoints using `curl`

