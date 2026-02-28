//package ru.courses;
//
//import com.sun.net.httpserver.HttpExchange;
//import com.sun.net.httpserver.HttpHandler;
//import com.sun.net.httpserver.HttpServer;
//
//import java.io.IOException;
//import java.io.OutputStream;
//import java.net.InetSocketAddress;
//import java.util.HashMap;
//import java.util.Map;
//
//public class GradeCheckStubServer {
//
//    private HttpServer server;
//    private int port;
//
//    public GradeCheckStubServer(int port) {
//        this.port = port;
//    }
//
//    public void start() throws IOException {
//        server = HttpServer.create(new InetSocketAddress(port), 0);
//
//        server.createContext("/checkGrade", new GradeCheckHandler());
//
//        server.createContext("/educ", new RatingHandler());
//
//        server.setExecutor(null);
//        server.start();
//        System.out.println("Stub server started on port " + port);
//    }
//
//    public void stop() {
//        if (server != null) {
//            server.stop(0);
//            System.out.println("Stub server stopped");
//        }
//    }
//
//    static class GradeCheckHandler implements HttpHandler {
//        @Override
//        public void handle(HttpExchange exchange) throws IOException {
//            String query = exchange.getRequestURI().getQuery();
//            Map<String, String> params = parseQuery(query);
//
//            String gradeStr = params.get("grade");
//            String response;
//
//            if (gradeStr != null) {
//                try {
//                    int grade = Integer.parseInt(gradeStr);
//                    boolean isValid = grade >= 2 && grade <= 5;
//                    response = String.valueOf(isValid);
//                } catch (NumberFormatException e) {
//                    response = "false";
//                }
//            } else {
//                response = "false";
//            }
//
//            exchange.getResponseHeaders().set("Content-Type", "text/plain");
//            exchange.sendResponseHeaders(200, response.length());
//
//            try (OutputStream os = exchange.getResponseBody()) {
//                os.write(response.getBytes());
//            }
//        }
//    }
//
//    static class RatingHandler implements HttpHandler {
//        @Override
//        public void handle(HttpExchange exchange) throws IOException {
//            String query = exchange.getRequestURI().getQuery();
//            Map<String, String> params = parseQuery(query);
//
//            String sumStr = params.get("sum");
//            String response;
//
//            if (sumStr != null) {
//                try {
//                    int sum = Integer.parseInt(sumStr);
//                    int rating = sum / 10 + 1;
//                    response = String.valueOf(rating);
//                } catch (NumberFormatException e) {
//                    response = "0";
//                }
//            } else {
//                response = "0";
//            }
//
//            exchange.getResponseHeaders().set("Content-Type", "text/plain");
//            exchange.sendResponseHeaders(200, response.length());
//
//            try (OutputStream os = exchange.getResponseBody()) {
//                os.write(response.getBytes());
//            }
//        }
//    }
//
//    private static Map<String, String> parseQuery(String query) {
//        Map<String, String> result = new HashMap<>();
//        if (query != null) {
//            String[] pairs = query.split("&");
//            for (String pair : pairs) {
//                String[] keyValue = pair.split("=");
//                if (keyValue.length == 2) {
//                    result.put(keyValue[0], keyValue[1]);
//                }
//            }
//        }
//        return result;
//    }
//}
