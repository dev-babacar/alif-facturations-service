package net.atos.alif.mappers;

import net.atos.alif.dto.ElementFactureDTO;
import net.atos.alif.entities.ElementFactureEntity;
import org.mapstruct.Mapper;

/**
 * A interface that ElementFactureMapper
 */
@Mapper(componentModel = "spring")
public interface ElementFactureMapper {

	/**
	 * Convert a ElementFactureDTO object to a ElementFactureEntity one
 	 */
    ElementFactureEntity toEntity(ElementFactureDTO elementFactureDTO);

	/**
	 * Convert a ElementFactureEntity object to a ElementFactureDTO one
 	 */
    ElementFactureDTO fromEntity(ElementFactureEntity elementFactureEntity);

}
