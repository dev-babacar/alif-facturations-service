package net.atos.alif.mappers;

import net.atos.alif.dto.FactureDTO;
import net.atos.alif.entities.FactureEntity;
import org.mapstruct.Mapper;

/**
 * A interface that FactureMapper
 */
@Mapper(componentModel = "spring")
public interface FactureMapper {

	/**
	 * Convert a FactureDTO object to a FactureEntity one
 	 */
    FactureEntity toEntity(FactureDTO factureDTO);

	/**
	 * Convert a FactureEntity object to a FactureDTO one
 	 */
    FactureDTO fromEntity(FactureEntity factureEntity);


}
