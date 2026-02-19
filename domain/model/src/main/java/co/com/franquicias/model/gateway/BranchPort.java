package co.com.franquicias.model.gateway;

import co.com.franquicias.model.Branch;
import reactor.core.publisher.Mono;

public interface BranchPort {

    Mono<Branch> saveBranch(Branch branch);

    Mono<Boolean> existByName(String name);

    Mono<Branch> findById(String id);

}
