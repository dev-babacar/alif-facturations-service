package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ElementFactureDTO;
import net.atos.alif.clients.dto.SupportDTO;
import net.atos.alif.clients.dto.ClasseDTO;
import net.atos.alif.clients.dto.MensualiteDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.entities.ElementFactureEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ElementFactureMapper;
import net.atos.alif.mappers.FactureMapper;
import net.atos.alif.repository.ElementFactureRepository;
import net.atos.alif.services.ElementFactureService;
import net.atos.alif.services.FactureService;
import net.atos.alif.clients.SupportFeignClient;
import net.atos.alif.clients.ClasseFeignClient;
import net.atos.alif.clients.MensualiteFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ElementFactureService}
 */
@Slf4j
@Service
public class ElementFactureServiceImpl implements ElementFactureService {

	@Autowired
	private ElementFactureRepository elementFactureRepository;

	@Autowired
	private ElementFactureMapper elementFactureMapper;

	@Autowired
	private FactureMapper factureMapper;

	@Autowired
	private FactureService factureService;

	@Autowired
	private SupportFeignClient supportFeignClient;

	@Autowired
	private ClasseFeignClient classeFeignClient;

	@Autowired
	private MensualiteFeignClient mensualiteFeignClient;

	@Override
	public ElementFactureDTO createElementFacture(ElementFactureDTO elementFactureDTO) throws Exception {

		// ElementFactureDTO object should not be null
		if (elementFactureDTO == null) {
			throw new Exception("Failed to create ElementFacture : provided ElementFactureDTO is null !");
		} else {
			ElementFactureEntity elementFactureEntity = elementFactureMapper.toEntity(elementFactureDTO);

			// Control the object's fields
			checkFields(elementFactureDTO);

			// From template : service-impl-control-feign-client-01-template-java.tpl
			// Set optional foreign key SupportEntity
			SupportDTO supportDTO = null;
			if (supportFeignClient != null) {
				Long supportId = elementFactureDTO.getSupportId();
				supportDTO = supportFeignClient.findSupportById(supportId).getBody();
				if (supportDTO != null) {
					elementFactureEntity.setSupportId(supportId);
				}
			}

			// From template : service-impl-control-feign-client-01-template-java.tpl
			// Set optional foreign key ClasseEntity
			ClasseDTO classeDTO = null;
			if (classeFeignClient != null) {
				Long classeId = elementFactureDTO.getClasseId();
				classeDTO = classeFeignClient.findClasseById(classeId).getBody();
				if (classeDTO != null) {
					elementFactureEntity.setClasseId(classeId);
				}
			}

			// From template : service-impl-control-feign-client-01-template-java.tpl
			// Set optional foreign key MensualiteEntity
			MensualiteDTO mensualiteDTO = null;
			if (mensualiteFeignClient != null) {
				Long mensualiteId = elementFactureDTO.getMensualiteId();
				mensualiteDTO = mensualiteFeignClient.findMensualiteById(mensualiteId).getBody();
				if (mensualiteDTO != null) {
					elementFactureEntity.setMensualiteId(mensualiteId);
				}
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key FactureEntity
			Long factureId = elementFactureDTO.getFactureId();
			FactureDTO factureDTO = factureService.findFactureById(factureId);
			if (factureDTO != null) {
				elementFactureEntity.setFactureEntity(factureMapper.toEntity(factureDTO));
			} else {
				throw new Exception(String.format("Failed to create ElementFactureEntity : Facture with id %d not found !", factureId));
			}

			// Start user code

			// End user code

			ElementFactureEntity createdElementFactureEntity = elementFactureRepository.save(elementFactureEntity);
			log.info("save() - ElementFacture with id {} created successfully", createdElementFactureEntity.getId());

			// Start user code

			// End user code

			return elementFactureMapper.fromEntity(createdElementFactureEntity);
		}
	}

	@Override
	public ElementFactureDTO findElementFactureById(Long id) {
		if (id != null) {
			Optional<ElementFactureEntity> optionalElementFactureEntity = elementFactureRepository.findById(id);
			if (optionalElementFactureEntity.isPresent()) {
				return elementFactureMapper.fromEntity(optionalElementFactureEntity.get());
			}
		}
		return null;
	}

	@Override
	public List<ElementFactureDTO> findAllElementFactures() {
       /* List<ElementFactureEntity> elementFactureEntityList = elementFactureRepository.findAll();
        List<ElementFactureDTO> ElementFactureDTOList = elementFactureEntityList
                .stream()
                .map(elementFactureMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} elementFactureEntityList found", ElementFactureDTOList.size());
        return ElementFactureDTOList;*/
		List<ElementFactureEntity> elementFactureEntityList = elementFactureRepository.findAll();
		List<ElementFactureDTO> elementFactureDTOList = new ArrayList<>();
		for (ElementFactureEntity elementFactureEntity : elementFactureEntityList){
			ElementFactureDTO elementFactureDTO = elementFactureMapper.fromEntity(elementFactureEntity);
			if (elementFactureEntity.getClasseId()!= null) {
				elementFactureDTO.setClasseId(elementFactureEntity.getClasseId());
			}
			if (elementFactureEntity.getNatureElement() != null) {
				elementFactureDTO.setNatureElement(elementFactureEntity.getNatureElement());
			}
			if (elementFactureEntity.getMensualiteId() != null) {
				elementFactureDTO.setMensualiteId(elementFactureEntity.getMensualiteId());
			}
			if (elementFactureEntity.getFactureEntity().getId() != null) {
				elementFactureDTO.setFactureId(elementFactureEntity.getFactureEntity().getId());
			}
			elementFactureDTOList.add(elementFactureDTO);
		}

		log.info("findAll() - {} elementFactureEntityList found", elementFactureDTOList.size());
		return elementFactureDTOList;
	}

	@Override
	public ElementFactureDTO updateElementFacture(ElementFactureDTO elementFactureDTO) throws Exception {

		// ElementFactureDTO object should not be null
		if (elementFactureDTO == null) {
			throw new Exception("Failed to update ElementFacture : provided ElementFactureDTO is null !");
		} else {

			// Control the object's fields
			checkFields(elementFactureDTO);

			Long elementFactureDTOId = elementFactureDTO.getId();
			ElementFactureEntity elementFactureEntity = elementFactureRepository.findById(elementFactureDTOId).orElse(null);

			if (elementFactureEntity == null) {
				throw new Exception(String.format("Failed to update ElementFacture : ElementFacture with id %d not found !", elementFactureDTOId));
			} else {

				// Copy attributes
				elementFactureEntity.setId(elementFactureDTO.getId());
				elementFactureEntity.setMontant(elementFactureDTO.getMontant());
				elementFactureEntity.setNatureElement(elementFactureDTO.getNatureElement());
				elementFactureEntity.setDateSuppression(elementFactureDTO.getDateSuppression());
				//elementFactureEntity.setOperationFactureList(elementFactureDTO.getOperationFactureList());


				// From template : service-impl-control-feign-client-01-template-java.tpl
				// Set optional foreign key SupportEntity
				SupportDTO supportDTO = null;
				if (supportFeignClient != null) {
					Long supportId = elementFactureDTO.getSupportId();
					supportDTO = supportFeignClient.findSupportById(supportId).getBody();
					if (supportDTO != null) {
						elementFactureEntity.setSupportId(supportId);
					}
				}

				// From template : service-impl-control-feign-client-01-template-java.tpl
				// Set optional foreign key ClasseEntity
				ClasseDTO classeDTO = null;
				if (classeFeignClient != null) {
					Long classeId = elementFactureDTO.getClasseId();
					classeDTO = classeFeignClient.findClasseById(classeId).getBody();
					if (classeDTO != null) {
						elementFactureEntity.setClasseId(classeId);
					}
				}

				// From template : service-impl-control-feign-client-01-template-java.tpl
				// Set optional foreign key MensualiteEntity
				MensualiteDTO mensualiteDTO = null;
				if (mensualiteFeignClient != null) {
					Long mensualiteId = elementFactureDTO.getMensualiteId();
					mensualiteDTO = mensualiteFeignClient.findMensualiteById(mensualiteId).getBody();
					if (mensualiteDTO != null) {
						elementFactureEntity.setMensualiteId(mensualiteId);
					}
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key FactureEntity
				Long factureId = elementFactureDTO.getFactureId();
				FactureDTO factureDTO = factureService.findFactureById(factureId);
				if (factureDTO != null) {
					elementFactureEntity.setFactureEntity(factureMapper.toEntity(factureDTO));
				} else {
					throw new Exception(String.format("Failed to update ElementFactureEntity : Facture with id %d not found !", factureId));
				}

				// Start user code

				// End user code

				ElementFactureEntity updatedElementFactureEntity = elementFactureRepository.save(elementFactureEntity);
				log.info("update() - ElementFactureEntity with id {} updated successfully", updatedElementFactureEntity.getId());

				// Start user code

				// End user code

				return elementFactureMapper.fromEntity(updatedElementFactureEntity);
			}
		}
	}

	@Override
	public void deleteElementFacture(Long id) {
		if (id != null) {
			ElementFactureEntity elementFactureEntity = elementFactureRepository.findById(id)
					.orElseThrow(() -> new EntityNotFoundException("ElementFacture with id " + id + " not found"));
			elementFactureRepository.delete(elementFactureEntity);
			log.info("delete() - ElementFacture with id {} deleted successfully", id);
		} else {
			log.error("delete() - Failed to delete ElementFacture. Id is null");
		}
	}

	@Override
	public boolean existsById(Long id) {
		return findElementFactureById(id) != null;
	}

	@Override
	public void checkFields(ElementFactureDTO elementFactureDTO) throws Exception {

		// Check all the mandatory fields should be set

		// Check Id
		if (elementFactureDTO.getId() == null) {
			throw new Exception("Attribute Id of elementFactureDTO should not be null !");
		}

		// Check Montant
		if (elementFactureDTO.getMontant() == null) {
			throw new Exception("Attribute Montant of elementFactureDTO should not be null !");
		}

		// Check NatureElement
		if (elementFactureDTO.getNatureElement() == null) {
			throw new Exception("Attribute NatureElement of elementFactureDTO should not be null !");
		}

		// Check factureId
		if (elementFactureDTO.getFactureId() == null) {
			throw new Exception("Attribute factureId of elementFactureDTO should not be null !");
		}

		// TODO Check all the unique values
	}
}
