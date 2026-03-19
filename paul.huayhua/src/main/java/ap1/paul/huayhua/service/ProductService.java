package ap1.paul.huayhua.service;

import ap1.paul.huayhua.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductService {

    Flux<Product> findAll();

    Mono<Product> findById(String id);

    Mono<Product> save(Product product);

    Mono<Product> update(String id, Product product);

    Mono<Void> delete(String id);

    Mono<Product> restore(String id);
}