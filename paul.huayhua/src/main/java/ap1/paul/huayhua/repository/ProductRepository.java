package ap1.paul.huayhua.repository;

import ap1.paul.huayhua.model.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ProductRepository extends ReactiveMongoRepository<Product, String> {
}