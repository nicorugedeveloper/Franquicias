package co.com.franquicias.dynamodb.mapper;

import co.com.franquicias.dynamodb.entity.ProductEntity;
import co.com.franquicias.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductAdapterMapper {

    ProductEntity toEntity(Product model);

    Product toModel(ProductEntity entity);

}
