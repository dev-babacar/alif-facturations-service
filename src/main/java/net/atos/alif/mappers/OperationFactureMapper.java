package net.atos.alif.mappers;

import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.entities.OperationFactureEntity;
import org.mapstruct.Mapper;

/**
 * A interface that OperationFactureMapper
 */
@Mapper(componentModel = "spring")
public interface OperationFactureMapper {

	/**
	 * Convert a OperationFactureDTO object to a OperationFactureEntity one
 	 */
    OperationFactureEntity toEntity(OperationFactureDTO operationFactureDTO);

	/**
	 * Convert a OperationFactureEntity object to a OperationFactureDTO one
 	 */
    OperationFactureDTO fromEntity(OperationFactureEntity operationFactureEntity);

}
