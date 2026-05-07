import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;

public class WebServiceServer {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Home Page
        server.createContext("/", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {

                String html =
                        "<html>" +
                        "<head>" +
                        "<title>Web Services</title>" +
                        "<style>" +
                        "body{font-family:Arial;background:#f2f2f2;padding:20px;}" +
                        ".box{background:white;padding:20px;border-radius:10px;width:400px;margin:auto;}" +
                        "h1{text-align:center;color:blue;}" +
                        "form{margin-bottom:20px;}" +
                        "input{padding:8px;margin:5px;width:90%;}" +
                        "button{padding:10px;background:blue;color:white;border:none;border-radius:5px;}" +
                        "</style>" +
                        "</head>" +

                        "<body>" +
                        "<div class='box'>" +

                        "<h1>Web Services</h1>" +

                        "<form action='/calc'>" +
                        "<h3>Addition</h3>" +
                        "<input type='text' name='a' placeholder='Enter A'>" +
                        "<input type='text' name='b' placeholder='Enter B'>" +
                        "<button type='submit'>Add</button>" +
                        "</form>" +

                        "<form action='/si'>" +
                        "<h3>Simple Interest</h3>" +
                        "<input type='text' name='p' placeholder='Principal'>" +
                        "<input type='text' name='r' placeholder='Rate'>" +
                        "<input type='text' name='t' placeholder='Time'>" +
                        "<button type='submit'>Calculate</button>" +
                        "</form>" +

                        "<form action='/hello'>" +
                        "<h3>Hello User</h3>" +
                        "<input type='text' name='name' placeholder='Enter Name'>" +
                        "<button type='submit'>Say Hello</button>" +
                        "</form>" +

                        "<form action='/km'>" +
                        "<h3>Miles to KM</h3>" +
                        "<input type='text' name='miles' placeholder='Miles'>" +
                        "<button type='submit'>Convert</button>" +
                        "</form>" +

                        "</div>" +
                        "</body>" +
                        "</html>";

                sendHTML(t, html);
            }
        });

        // Addition
        server.createContext("/calc", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {

                String[] params = t.getRequestURI().getQuery().split("&");

                double a = Double.parseDouble(params[0].split("=")[1]);
                double b = Double.parseDouble(params[1].split("=")[1]);

                double sum = a + b;

                sendHTML(t,
                        "<h1>Sum is " + sum + "</h1>" +
                        "<a href='/'>Back</a>");
            }
        });

        // Simple Interest
        server.createContext("/si", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {

                String[] params = t.getRequestURI().getQuery().split("&");

                double p = Double.parseDouble(params[0].split("=")[1]);
                double r = Double.parseDouble(params[1].split("=")[1]);
                double time = Double.parseDouble(params[2].split("=")[1]);

                double si = p * r * time / 100;

                sendHTML(t,
                        "<h1>Simple Interest = " + si + "</h1>" +
                        "<a href='/'>Back</a>");
            }
        });

        // Hello
        server.createContext("/hello", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {

                String name = t.getRequestURI().getQuery().split("=")[1];

                sendHTML(t,
                        "<h1>Hello " + name + "</h1>" +
                        "<a href='/'>Back</a>");
            }
        });

        // Miles to KM
        server.createContext("/km", new HttpHandler() {
            public void handle(HttpExchange t) throws IOException {

                double miles = Double.parseDouble(
                        t.getRequestURI().getQuery().split("=")[1]);

                double km = miles * 1.60934;

                sendHTML(t,
                        "<h1>" + miles + " miles = " + km + " km</h1>" +
                        "<a href='/'>Back</a>");
            }
        });

        server.start();

        System.out.println("Server started at http://localhost:8080");
    }

    static void sendHTML(HttpExchange t, String response) throws IOException {

        t.getResponseHeaders().set("Content-Type", "text/html");

        t.sendResponseHeaders(200, response.length());

        OutputStream os = t.getResponseBody();

        os.write(response.getBytes());

        os.close();
    }
}