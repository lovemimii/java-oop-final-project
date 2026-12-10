// this will be the main class for the project and will contain the main method to run the application
// it will create an instance of the CharacterRoster class and call the methods to get the characters and their stats
// All code for the actual website format will be in the index.html file
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        // Load all Heroes and Villains from characters.csv via CharacterRoster
        CharacterRoster roster = new CharacterRoster();

        HttpServer server = HttpServer.create(new InetSocketAddress(1234), 0);

        // Serve the HTML5 interface
        server.createContext("/", exchange -> {
            try (InputStream is = App.class.getResourceAsStream("index.html")) {
                if (is == null) {
                    sendResponse(exchange, 404, "text/plain; charset=UTF-8",
                        "index.html not found! Make sure index.html is inside the src/ folder next to App.java.".getBytes(StandardCharsets.UTF_8));
                    return;
                }
                sendResponse(exchange, 200, "text/html; charset=UTF-8", is.readAllBytes());
            } catch (Exception e) {
                e.printStackTrace();
                sendResponse(exchange, 500, "text/plain; charset=UTF-8",
                    ("Server error: " + e.getMessage()).getBytes(StandardCharsets.UTF_8));
            }
        });

        // Serve all characters (Heroes + Villains + Anti-Heros) as JSON
        server.createContext("/api/characters", exchange -> {
            sendJsonList(exchange, roster.getAllCharacters());
        });

        server.createContext("/Images/", exchange -> {
            String fileName = exchange.getRequestURI().getPath()
            .substring("/Images/".length());

            try (InputStream is = App.class.getResourceAsStream("Images/" + fileName)) {

                if (is == null) {
                    exchange.sendResponseHeaders(404, -1);
                return;
                }
            byte[] imageBytes = is.readAllBytes();

            exchange.getResponseHeaders().set("Content-Type", "image/jpeg");
            exchange.sendResponseHeaders(200, imageBytes.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(imageBytes);
            }
            } catch (Exception e) {
                e.printStackTrace();
                exchange.sendResponseHeaders(500, -1);
                return;
            }

    });

    // Start server AFTER registering all contexts
    server.start();

    System.out.println("Server running! Open http://localhost:1234 in your browser");
    System.out.println("Loaded " + roster.getAllCharacters().size() + " characters from CSV.");
}

    // Helper method to serialize any list of MarvelCharacter objects to JSON
    private static void sendJsonList(HttpExchange exchange, List<MarvelCharacter> list) throws IOException {
        try {
            String json = "[" + String.join(",", list.stream().map(MarvelCharacter::toJson).toList()) + "]";
            sendResponse(exchange, 200, "application/json; charset=UTF-8", json.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            e.printStackTrace();
            sendResponse(exchange, 500, "text/plain; charset=UTF-8",
                ("JSON error: " + e.getMessage()).getBytes(StandardCharsets.UTF_8));
        }
    }

    // Helper method to send clean HTTP responses
    private static void sendResponse(HttpExchange exchange, int statusCode, String contentType, byte[] body) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.sendResponseHeaders(statusCode, body.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(body);
        }
    }
}