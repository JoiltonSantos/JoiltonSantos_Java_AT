package infnet.JoiltonSantos.ZoushokiAPI.client;

import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class ListarQuadrinhosClient {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conn = (HttpURLConnection)
            URI.create("http://localhost:7000/quadrinhos").toURL().openConnection();
        conn.setRequestMethod("GET");

        int code = conn.getResponseCode();
        String body = new String(conn.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        System.out.println("HTTP " + code);
        System.out.println(body);
    }
}
