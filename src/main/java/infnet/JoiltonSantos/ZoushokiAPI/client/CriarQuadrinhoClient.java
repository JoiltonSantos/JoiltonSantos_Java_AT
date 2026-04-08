package infnet.JoiltonSantos.ZoushokiAPI.client;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class CriarQuadrinhoClient {

    public static void main(String[] args) throws Exception {
        String json = """
            {
              "titulo": "Vagabond",
              "autor": "Takehiko Inoue",
              "genero": "Acao",
              "tipo": "MANGA",
              "anoPublicacao": 1998,
              "volumes": 37
            }
            """;

        HttpURLConnection conn = (HttpURLConnection)
            URI.create("http://localhost:7000/quadrinhos").toURL().openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        int code = conn.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? conn.getInputStream() : conn.getErrorStream();
        String body = is != null ? new String(is.readAllBytes(), StandardCharsets.UTF_8) : "(sem corpo)";

        System.out.println("HTTP " + code);
        System.out.println(body);
    }
}
