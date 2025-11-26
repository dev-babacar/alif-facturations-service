package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.CaisseDTO;
import net.atos.alif.clients.dto.DeviseDTO;
import net.atos.alif.entities.CaisseEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.CaisseMapper;

import net.atos.alif.repository.CaisseRepository;
import net.atos.alif.services.CaisseService;

import net.atos.alif.clients.DeviseFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link CaisseService}
 */
@Slf4j
@Service
public class CaisseServiceImpl implements CaisseService {

    @Autowired
    private CaisseRepository caisseRepository;

    @Autowired
    private CaisseMapper caisseMapper;

	@Autowired
	private DeviseFeignClient deviseFeignClient;

    @Override
    public CaisseDTO createCaisse(CaisseDTO caisseDTO) throws Exception {
        
		// CaisseDTO object should not be null
		if (caisseDTO == null) {
			throw new Exception("Failed to create Caisse : provided CaisseDTO is null !");
		} else {
            CaisseEntity caisseEntity = caisseMapper.toEntity(caisseDTO);

			// Control the object's fields
			checkFields(caisseDTO);
			
			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key DeviseEntity
			DeviseDTO deviseDTO = null;
			if (deviseFeignClient != null) {
				Long deviseId = caisseDTO.getDeviseDTO().getId();
				deviseDTO = deviseFeignClient.findDeviseById(deviseId).getBody();
				if (deviseDTO != null) {
					caisseEntity.setDeviseId(deviseId);
				} else {
					throw new Exception(String.format("Failed to create CaisseEntity : Devise with id %d not found !", deviseId));
				}
			} else {
				throw new Exception(String.format("Failed to create CaisseEntity : Devise feign client not loaded !"));
			}
			
			// Start user code
			
			// End user code

            CaisseEntity createdCaisseEntity = caisseRepository.save(caisseEntity);
            log.info("save() - Caisse with id {} created successfully", createdCaisseEntity.getId());

			// Start user code
			
			// End user code

            return caisseMapper.fromEntity(createdCaisseEntity);
        }
    }

    @Override
    public CaisseDTO findCaisseById(Long id) {
		// From template : service-impl-method-find-by-Id-02.tpl
		if (id != null) {
			CaisseEntity caisseEntity = caisseRepository.findById(id).get();
			if (caisseEntity != null) {
				CaisseDTO caisseDTO = caisseMapper.fromEntity(caisseEntity);
				// From template : service-impl-method-find-by-id-02-subcode-02.tpl
				caisseDTO.setDeviseDTO(deviseFeignClient.findDeviseById(caisseEntity.getDeviseId()).getBody());
				return caisseDTO;
			}
		}
		return null;
    }

    @Override
    public List<CaisseDTO> findAllCaisses() {
        // From template : service-impl-method-find-all-02.tpl
		List<CaisseEntity> caisseEntityList = caisseRepository.findAll();
			
		List<CaisseDTO> caisseDTOList = new ArrayList<>();
		
		// For each CaisseEntity we build CaisseDTO and
		// then update its parent class attributes 
		for (CaisseEntity caisseEntity : caisseEntityList) {
			
			CaisseDTO caisseDTO = findCaisseById(caisseEntity.getId());
			
			// Start user code
			
			// End user code
			
			caisseDTOList.add(caisseDTO);
		}
		
		log.info("findAll() - {} caisseEntityList found", caisseDTOList.size());
		
		return caisseDTOList;
    }

    @Override
    public CaisseDTO updateCaisse(CaisseDTO caisseDTO) throws Exception {

		// CaisseDTO object should not be null
		if (caisseDTO == null) {
			throw new Exception("Failed to update Caisse : provided CaisseDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(caisseDTO);

            Long caisseDTOId = caisseDTO.getId();
            CaisseEntity caisseEntity = caisseRepository.findById(caisseDTOId).orElse(null);

            if (caisseEntity == null) {
				throw new Exception(String.format("Failed to update Caisse : Caisse with id %d not found !", caisseDTOId));
			} else {
				
				// Copy attributes
				caisseEntity.setId(caisseDTO.getId());
				caisseEntity.setSoldeInitial(caisseDTO.getSoldeInitial());
				caisseEntity.setType(caisseDTO.getType());

				
				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key DeviseEntity
				DeviseDTO deviseDTO = null;
				if (deviseFeignClient != null) {
					Long deviseId = caisseDTO.getDeviseDTO().getId();
					deviseDTO = deviseFeignClient.findDeviseById(deviseId).getBody();
					if (deviseDTO != null) {
						caisseEntity.setDeviseId(deviseId);
					} else {
						throw new Exception(String.format("Failed to update CaisseEntity : Devise with id %d not found !", deviseId));
					}
				} else {
					throw new Exception(String.format("Failed to update CaisseEntity : Devise feign client not loaded !"));
				}

				// Start user code
				
				// End user code
                
                CaisseEntity updatedCaisseEntity = caisseRepository.save(caisseEntity);
                log.info("update() - CaisseEntity with id {} updated successfully", updatedCaisseEntity.getId());

				// Start user code
				
				// End user code

                return caisseMapper.fromEntity(updatedCaisseEntity);
            }
        }
    }

    @Override
    public void deleteCaisse(Long id) {
        if (id != null) {
            CaisseEntity caisseEntity = caisseRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Caisse with id " + id + " not found"));
            caisseRepository.delete(caisseEntity);
            log.info("delete() - Caisse with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Caisse. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findCaisseById(id) != null;
    }
	
	@Override
	public void checkFields(CaisseDTO caisseDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check SoldeInitial
		if (caisseDTO.getSoldeInitial() == null) {
			throw new Exception("Attribute SoldeInitial of caisseDTO should not be null !");
		}

		// Check Type
		if (caisseDTO.getType() == null) {
			throw new Exception("Attribute Type of caisseDTO should not be null !");
		}

		// Check DeviseDTO
		if (caisseDTO.getDeviseDTO() == null || caisseDTO.getDeviseDTO().getId() == null) {
			throw new Exception("Attribute DeviseDTO of caisseDTO and/or its PK should not be null !");
		}
		
		// TODO Check all the unique values
	}
	
	// Start user code
	
	// End user code	
}
