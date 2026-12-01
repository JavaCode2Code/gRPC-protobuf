# Testing the gRPC stock trading client

The client consumes the gRPC service provided by the sibling
`grpc-stock-trading-server` project. The server listens on port `50052`, and
the client is configured to connect to `localhost:50052`.

## Automated tests

Run each project's tests from its own directory:

```powershell
Set-Location D:\Projects\Webservices\SoapApi\grpc-stock-trading-server
.\mvnw.cmd clean test

Set-Location D:\Projects\Webservices\SoapApi\grpc-stock-trading-client
.\mvnw.cmd clean test
```

These are context tests, not end-to-end RPC tests. The client test mocks
`StockService`; the server test mocks `StockRepository` and excludes database
auto-configuration. Neither test requires a running gRPC server or a database.
H2 is not used.

## Manual end-to-end check

1. Start MySQL and create the `testdb` database. Configure the server's
   `src/main/resources/application.properties` with valid local MySQL
   credentials. The server uses MySQL; do not use the test database settings
   for this manual run.
2. Ensure the `stocks` table contains a row for `GOOGLE`. Hibernate creates or
   updates the table from the `Stock` entity when the server starts. For
   example, after the table exists:

   ```sql
   INSERT INTO stocks (stock_symbol, price, last_updated)
   VALUES ('GOOGLE', 170.90, CURRENT_TIMESTAMP);
   ```

3. In a terminal, start the server:

   ```powershell
   Set-Location D:\Projects\Webservices\SoapApi\grpc-stock-trading-server
   .\mvnw.cmd spring-boot:run
   ```

4. In a second terminal, start the client:

   ```powershell
   Set-Location D:\Projects\Webservices\SoapApi\grpc-stock-trading-client
   .\mvnw.cmd spring-boot:run
   ```

The client requests the `GOOGLE` quote at startup and prints the returned
symbol, price, and timestamp. If the call fails, check that the server started
successfully, MySQL is reachable with the configured credentials, the `GOOGLE`
row exists, and both applications use port `50052`.
