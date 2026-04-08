package infnet.JoiltonSantos.ZoushokiAPI.client;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class BuscarQuadrinhoClient {

    public static void main(String[] args) throws Exception {
        String id = args.length > 0 ? args[0] : "1";

        HttpURLConnection conn = (HttpURLConnection)
            URI.create("http://localhost:7000/quadrinhos/" + id).toURL().openConnection();
        conn.setRequestMethod("GET");

        int code = conn.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
        String body = is != null ? new String(is.readAllBytes(), StandardCharsets.UTF_8) : "(sem corpo)";

        System.out.println("HTTP " + code);
        System.out.println(body);
    }
}
