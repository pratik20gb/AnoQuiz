import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class WebServer {
    public static void main(String[] args) throws Exception{

        //creating a server
        HttpServer server  =HttpServer.create(
                new InetSocketAddress("127.0.0.1",8080),0
        );

        //what to do when a browser requests a URL
        server.createContext("/",exchange -> {
            byte[] page = "<h1>AnoQuiz</h1><p>Java web server works!</p>"
                    .getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, page.length);
            exchange.getResponseBody().write(page);
            exchange.close();
        });
        server.createContext("/quiz",exchange -> {
            Questions q = new Questions(
                    "What executes Java Bytecode?",
                    new String[]{"JDK","JVM","Compiler","IDE"},
                    "B"
            );
            String html  ="<h1>" + q.getText() + "</h1>";
            byte[] page = html.getBytes(StandardCharsets.UTF_8);


            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, page.length);
            exchange.getResponseBody().write(page);
            exchange.close();
        });

        server.start();
        System.out.println("Server running at http://localhost:8080/");
    }
}
