import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;


public class TodoApp {
    public static void main(String[] args) {
        try {
            String portEnv = System.getenv("PORT");
            int port = 8000; // default fallback

            if (portEnv != null) {
                try {
                    port = Integer.parseInt(portEnv);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid PORT env value. Using default port 8000.");
                }
            }

            HttpServer serverinstance = HttpServer.create(new InetSocketAddress(8000), 0);
            serverinstance.createContext("/", new RequestHandler());
            serverinstance.setExecutor(null);
            serverinstance.start();
            String output = String.format("Server is running on port %d", port);
            System.out.println(output);
    } catch (IOException e) {
            System.out.println("Error encountered while starting server:" + e.getMessage());
    }
}

static class RequestHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        if (!method.equalsIgnoreCase("GET")) {
            exchange.sendResponseHeaders(405, -1);
            return;
        }

        String response = "Welcome to the TODO APP";
        exchange.sendResponseHeaders(200, response.length());
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}  }