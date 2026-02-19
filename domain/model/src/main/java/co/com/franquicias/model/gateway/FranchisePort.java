package co.com.franquicias.model.gateway;

import co.com.franquicias.model.Franchise;
import reactor.core.publisher.Mono;

public interface FranchisePort {

    Mono<Franchise> saveFranchise(Franchise franchise);

    Mono<Boolean> existByName(String name);

    Mono<Franchise> findById(String id);

}
