package co.com.franquicias.validator.mapper;

import co.com.franquicias.model.Branch;
import co.com.franquicias.validator.dto.BranchDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    @Mapping(target = "name", expression = "java(dto.getName() != null ? dto.getName().toUpperCase() : null)")
    Branch toModel(BranchDto dto);

    BranchDto toDto(Branch model);

}
