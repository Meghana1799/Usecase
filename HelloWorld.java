import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HelloWorld {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 9090), 0);

        server.createContext("/", exchange -> {
            byte[] response = "Hello World from Docker!"
                .getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, response.length);

            try (var os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.start();

        System.out.println("Server running on port 8080");
    }
}
