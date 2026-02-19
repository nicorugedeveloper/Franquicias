package co.com.franquicias.dynamodb.mapper;

import co.com.franquicias.dynamodb.entity.FranchiseEntity;
import co.com.franquicias.model.Franchise;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FranchiseAdapterMapper {

    FranchiseEntity toEntity(Franchise model);

    Franchise toModel(FranchiseEntity entity);

}
