package infnet.JoiltonSantos.ZoushokiAPI;

import infnet.JoiltonSantos.ZoushokiAPI.repository.QuadrinhoRepository;
import io.javalin.Javalin;
import org.junit.jupiter.api.*;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ZoushokiApiApplicationTests {

    private static Javalin app;
    private static final int PORT = 7001;

    @BeforeAll
    static void iniciarServidor() {
        app = AppFactory.createApp(new QuadrinhoRepository());
        app.start(PORT);
    }

    @AfterAll
    static void pararServidor() {
        app.stop();
    }

    private static String url(String path) {
        return "http://localhost:" + PORT + path;
    }

    private static String lerResposta(HttpURLConnection conn) throws Exception {
        int code = conn.getResponseCode();
        InputStream is = (code >= 200 && code < 300)
            ? conn.getInputStream()
            : conn.getErrorStream();
        if (is == null) return "";
        return new String(is.readAllBytes(), StandardCharsets.UTF_8);
    }

    @Test
    @Order(1)
    void testPostQuadrinhos_retorna201() throws Exception {
        String json = """
            {
              "titulo": "Akira",
              "autor": "Katsuhiro Otomo",
              "genero": "Sci-Fi",
              "tipo": "MANGA",
              "anoPublicacao": 1982,
              "volumes": 6
            }
            """;

        HttpURLConnection conn = (HttpURLConnection) URI.create(url("/quadrinhos")).toURL().openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        assertEquals(201, conn.getResponseCode(), "POST /quadrinhos deve retornar 201");
    }

    @Test
    @Order(2)
    void testGetQuadrinhoById_retornaItemCadastrado() throws Exception {
        HttpURLConnection conn = (HttpURLConnection) URI.create(url("/quadrinhos/1")).toURL().openConnection();
        conn.setRequestMethod("GET");

        int code = conn.getResponseCode();
        String body = lerResposta(conn);

        assertEquals(200, code, "GET /quadrinhos/1 deve retornar 200");
        assertTrue(body.contains("Akira"), "Resposta deve conter o titulo 'Akira'");
    }

    @Test
    @Order(3)
    void testGetAllQuadrinhos_retornaArrayNaoVazio() throws Exception {
        HttpURLConnection conn = (HttpURLConnection) URI.create(url("/quadrinhos")).toURL().openConnection();
        conn.setRequestMethod("GET");

        assertEquals(200, conn.getResponseCode(), "GET /quadrinhos deve retornar 200");

        String body = lerResposta(conn);
        assertTrue(body.startsWith("["), "Resposta deve ser um array JSON");
        assertFalse(body.equals("[]"), "Array nao deve estar vazio apos criacao");
    }

    @Test
    @Order(4)
    void testGetHello_retorna200ETextoCorreto() throws Exception {
        HttpURLConnection conn = (HttpURLConnection) URI.create(url("/hello")).toURL().openConnection();
        conn.setRequestMethod("GET");

        assertEquals(200, conn.getResponseCode(), "GET /hello deve retornar 200");

        String body = lerResposta(conn);
        assertEquals("Hello, Javalin!", body, "Corpo da resposta deve ser 'Hello, Javalin!'");
    }
}
