package infnet.JoiltonSantos.ZoushokiAPI.repository;

import infnet.JoiltonSantos.ZoushokiAPI.model.Quadrinho;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class QuadrinhoRepository {

    private final CopyOnWriteArrayList<Quadrinho> store = new CopyOnWriteArrayList<>();
    private final AtomicInteger counter = new AtomicInteger(0);

    public Quadrinho save(Quadrinho q) {
        q.setId(counter.incrementAndGet());
        store.add(q);
        return q;
    }

    public List<Quadrinho> findAll() {
        return Collections.unmodifiableList(store);
    }

    public Optional<Quadrinho> findById(int id) {
        return store.stream().filter(q -> q.getId() == id).findFirst();
    }
}
