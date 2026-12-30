# Java Mati Backend

This is the backend and database docker repository for the Java Mati project.

### Architecture (local development)

1. Containing in this backend repository:

   - Spring for the backend.
   - Docker for booting the database.

2. Also:

   - JavaFX as a desktop application, as a separate project.

### How to run:

1. Run backend. The file containing the main class is `JavamatiBackendApplication.java`.
2. Run the docker with:

    ```
    docker compose up -d
    ```

3. Now, start the main desktop application for the Java Mati.