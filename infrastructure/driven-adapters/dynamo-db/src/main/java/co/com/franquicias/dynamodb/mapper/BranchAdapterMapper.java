package co.com.franquicias.dynamodb.mapper;

import co.com.franquicias.dynamodb.entity.BranchEntity;
import co.com.franquicias.model.Branch;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BranchAdapterMapper {

    BranchEntity toEntity(Branch model);

    Branch toModel(BranchEntity entity);

}
