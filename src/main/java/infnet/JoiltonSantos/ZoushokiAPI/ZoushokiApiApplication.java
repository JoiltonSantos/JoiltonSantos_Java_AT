package infnet.JoiltonSantos.ZoushokiAPI;

import infnet.JoiltonSantos.ZoushokiAPI.repository.QuadrinhoRepository;

public class ZoushokiApiApplication {

    public static void main(String[] args) {
        QuadrinhoRepository repo = new QuadrinhoRepository();
        AppFactory.createApp(repo).start(7000);
    }
}
