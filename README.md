
# PulseDesk

PulseDesk is a platform that collect user comments and by running it through AI model determines whether the comments are a suggestion or a complaint and creates a ticket with a category, title, severity of the issue from low to high.
It allows for creation of comments, viewing of all comments, viewing of all tickets and getting a specific ticket based of its id. The ticket and comment information is saved inside a H2 database that use file-based storage.

## Technologies used

### Backend
- Java 17
- Spring Boot 4.0.x
- Spring Data JPA
- H2 Database
- Hugging Face Inference API
- Gradle

### Frontend
- React 18
- Vite
- Axios
- React Router DOM

## Prerequisites

- Java 17 or higher
- Node.js 18+ and npm
- Gradle
- Hugging Face API token (personal token required)

## Running the program

Before you run the program it is important to provide a huggingface API token to 'huggingface.api.token' in src/main/resources/application.properties (you can get it from https://huggingface.co/settings/tokens). It should look something like: "huggingface.api.token=hf_XXXXXXXXXXXXXXX"

### Detailed steps for API token set up
Configure Hugging Face API Token:

1. Log in to Hugging Face
1. Go to Settings → Access Tokens
1.Create a new token (read access)
1. Open src/main/resources/application.properties
1. After "huggingface.api.token=" insert your API token

## Run the backend

In project root on Windows powershell terminal
```bash
.\gradlew.bat bootRun
```
or alternatively run it with Intelij idea by running PulsedeskApplication.java file

## Run the frontend
To run the frontend from the project root do this:
```bash
cd frontend
npm install
npm run dev
```
if a browser tab did not open you can also type in 'o' into the terminal

## View H2 database
Go to 'http://localhost:8080/h2-console' link in browser and to connect to it have these settings:
- Saved Settings: Generic H2 (Embedded)
- Setting Name: Generic H2 (Embedded)
- Driver Class: org.h2.Driver
- JDBC URL: jdbc:h2:file:./data/pulsedeskdb
- User Name: sa
- Password: 

Password field should remain empty. Then you can press 'connect' button to connect to it. Make sure that the backend is running when you are doing this.
