package infnet.JoiltonSantos.ZoushokiAPI.controller;

import io.javalin.Javalin;

import java.time.Instant;
import java.util.Map;

public class HelloController {

    public static void register(Javalin app) {

        app.get("/hello", ctx -> {
            ctx.contentType("text/plain");
            ctx.result("Hello, Javalin!");
        });

        app.get("/status", ctx -> {
            ctx.json(Map.of(
                "status", "ok",
                "timestamp", Instant.now().toString()
            ));
        });

        app.post("/echo", ctx -> {
            @SuppressWarnings("unchecked")
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            ctx.json(body);
        });

        app.get("/saudacao/{nome}", ctx -> {
            String nome = ctx.pathParam("nome");
            ctx.json(Map.of("mensagem", "Olá, " + nome + "!"));
        });
    }
}
