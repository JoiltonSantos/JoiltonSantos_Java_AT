package infnet.JoiltonSantos.ZoushokiAPI.controller;

import infnet.JoiltonSantos.ZoushokiAPI.model.Quadrinho;
import infnet.JoiltonSantos.ZoushokiAPI.repository.QuadrinhoRepository;
import io.javalin.Javalin;

public class QuadrinhoController {

    public static void register(Javalin app, QuadrinhoRepository repo) {

        app.post("/quadrinhos", ctx -> {
            Quadrinho q = ctx.bodyAsClass(Quadrinho.class);
            repo.save(q);
            ctx.json(q).status(201);
        });

        app.get("/quadrinhos", ctx -> {
            ctx.json(repo.findAll());
        });

        app.get("/quadrinhos/{id}", ctx -> {
            int id = ctx.pathParamAsClass("id", Integer.class).get();
            repo.findById(id)
                .ifPresentOrElse(
                    q -> ctx.json(q),
                    () -> ctx.status(404)
                );
        });
    }
}
