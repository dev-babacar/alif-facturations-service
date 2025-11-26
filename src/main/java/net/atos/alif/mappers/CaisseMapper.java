package net.atos.alif.mappers;

import net.atos.alif.dto.CaisseDTO;
import net.atos.alif.entities.CaisseEntity;
import org.mapstruct.Mapper;

/**
 * A interface that CaisseMapper
 */
@Mapper(componentModel = "spring")
public interface CaisseMapper {

	/**
	 * Convert a CaisseDTO object to a CaisseEntity one
 	 */
    CaisseEntity toEntity(CaisseDTO caisseDTO);

	/**
	 * Convert a CaisseEntity object to a CaisseDTO one
 	 */
    CaisseDTO fromEntity(CaisseEntity caisseEntity);

}
