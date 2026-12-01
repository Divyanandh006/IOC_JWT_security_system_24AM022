# Security Project

## Configuration

Set these environment variables before starting the application:

- `SPRING_SECURITY_USER_PASSWORD`: password for Spring Security's default user.
- `DB_PASSWORD`: password for the local MySQL database.
- `JWT_SECRET`: Base64-encoded random key containing at least 256 bits.

The database URL and username default to `jdbc:mysql://localhost:3306/securitydb`
and `root`.

Run the application from this directory with `mvnw spring-boot:run` on
Windows (`mvnw.cmd spring-boot:run`).
