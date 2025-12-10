import java.util.UUID;
import java.time.Instant;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class RandomString {

    private static volatile Instant lastTimestamp = Instant.now();
    private static String randomString = UUID.randomUUID().toString();

    public static void main(String[] args) throws Exception {

        // Read PORT env var (default 8000)
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8000"));

        // Start HTTP server
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new StatusHandler());
        server.start();

        System.out.println("HTTP server running on port " + port);

        // Background logging loop
        while (true) {
            lastTimestamp = Instant.now();
            System.out.println(lastTimestamp.toString() + ": " + randomString);
            Thread.sleep(5000);
        }
    }

    static class StatusHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {

            if (!exchange.getRequestMethod().equalsIgnoreCase("GET")) {
                exchange.sendResponseHeaders(405, -1); // Method Not Allowed
                return;
            }

            String json = String.format(
                    "{\"timestamp\":\"%s\", \"randomString\":\"%s\"}",
                    lastTimestamp.toString(),
                    randomString
            );

            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, json.getBytes().length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(json.getBytes());
            }
        }
    }
}