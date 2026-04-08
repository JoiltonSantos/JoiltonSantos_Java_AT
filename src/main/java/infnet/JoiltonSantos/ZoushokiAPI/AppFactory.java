package infnet.JoiltonSantos.ZoushokiAPI;

import infnet.JoiltonSantos.ZoushokiAPI.controller.HelloController;
import infnet.JoiltonSantos.ZoushokiAPI.controller.QuadrinhoController;
import infnet.JoiltonSantos.ZoushokiAPI.repository.QuadrinhoRepository;
import io.javalin.Javalin;

public class AppFactory {

    public static Javalin createApp(QuadrinhoRepository repo) {
        Javalin app = Javalin.create();
        HelloController.register(app);
        QuadrinhoController.register(app, repo);
        return app;
    }
}
