package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.clients.ApprenantFeignClient;
import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.clients.dto.CompteUtilisateurDTO;
import net.atos.alif.dto.ElementFactureDTO;
import net.atos.alif.entities.FactureEntity;
import net.atos.alif.entities.OperationFactureEntity;
import javax.persistence.EntityNotFoundException;

import net.atos.alif.enums.ModePaiement;
import net.atos.alif.enums.NatureOperation;
import net.atos.alif.mappers.OperationFactureMapper;
import net.atos.alif.mappers.ElementFactureMapper;
import net.atos.alif.repository.FactureRepository;
import net.atos.alif.repository.OperationFactureRepository;
import net.atos.alif.services.OperationFactureService;
import net.atos.alif.services.OperationFactureService;
import net.atos.alif.services.ElementFactureService;
import net.atos.alif.clients.CompteUtilisateurFeignClient;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link OperationFactureService}
 */
@Slf4j
@Service
public class OperationFactureServiceImpl implements OperationFactureService {

    @Autowired
    private OperationFactureRepository operationFactureRepository;

	private static final String maxDate = "9999-12-31";
	private static final String minDate = "0001-01-01";

    @Autowired
    private OperationFactureMapper operationFactureMapper;

    @Autowired
	private ElementFactureMapper elementFactureMapper;

    @Autowired
	private OperationFactureService operationFactureService;

	@Autowired
	private ElementFactureService elementFactureService;
	
	@Autowired
	private CompteUtilisateurFeignClient compteUtilisateurFeignClient;

	// Start user code
	@Autowired
	private ApprenantFeignClient apprenantFeignClient;
    @Autowired
    private FactureRepository factureRepository;

	@Override
    public OperationFactureDTO createOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception {
        
		// OperationFactureDTO object should not be null
		if (operationFactureDTO == null) {
			throw new Exception("Failed to create OperationFacture : provided OperationFactureDTO is null !");
		} else {
            OperationFactureEntity operationFactureEntity = operationFactureMapper.toEntity(operationFactureDTO);

			// Control the object's fields
			checkFields(operationFactureDTO);
			
			// From template : service-impl-control-non-feign-client-01-template-java.tpl
			// Set optional foreign key OperationFactureEntity
			OperationFactureDTO operationFactureDTOOperationAnnulee = operationFactureService.findOperationFactureById(operationFactureDTO.getOperationFactureId());
			if (operationFactureDTOOperationAnnulee != null) {
				operationFactureEntity.setOperationAnnuleeEntity(operationFactureMapper.toEntity(operationFactureDTOOperationAnnulee));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key CompteUtilisateurEntity
			CompteUtilisateurDTO compteUtilisateurDTOSaisiPar = null;
			if (compteUtilisateurFeignClient != null) {
				Long compteUtilisateurSaisiParId = operationFactureDTO.getCompteUtilisateurSaisiParId();
				compteUtilisateurDTOSaisiPar = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurSaisiParId).getBody();
				if (compteUtilisateurDTOSaisiPar != null) {
					operationFactureEntity.setCompteUtilisateurSaisiParId(compteUtilisateurSaisiParId);
				} else {
					throw new Exception(String.format("Failed to create OperationFactureEntity : CompteUtilisateur with id %d not found !", compteUtilisateurSaisiParId));
				}
			} else {
				throw new Exception(String.format("Failed to create OperationFactureEntity : CompteUtilisateur feign client not loaded !"));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ElementFactureEntity
			Long elementFactureId = operationFactureDTO.getElementFactureId();
			ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementFactureId);
			if (elementFactureDTO != null) {
				operationFactureEntity.setElementFactureEntity(elementFactureMapper.toEntity(elementFactureDTO));
			} else {
				throw new Exception(String.format("Failed to create OperationFactureEntity : ElementFacture with id %d not found !", elementFactureId));
			}
			
			// Start user code

			
			// End user code

            OperationFactureEntity createdOperationFactureEntity = operationFactureRepository.save(operationFactureEntity);
            log.info("save() - OperationFacture with id {} created successfully", createdOperationFactureEntity.getId());

			// Start user code
			
			// End user code

            return operationFactureMapper.fromEntity(createdOperationFactureEntity);
        }
    }

    @Override
    public OperationFactureDTO findOperationFactureById(Long id) {
		if (id != null) {
			Optional<OperationFactureEntity> optionalOperationFactureEntity = operationFactureRepository.findById(id);
			if (optionalOperationFactureEntity.isPresent()) {
				return operationFactureMapper.fromEntity(optionalOperationFactureEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<OperationFactureDTO> findAllOperationFactures() {
        /*List<OperationFactureEntity> operationFactureEntityList = operationFactureRepository.findAll();
        List<OperationFactureDTO> OperationFactureDTOList = operationFactureEntityList
                .stream()
                .map(operationFactureMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} operationFactureEntityList found", OperationFactureDTOList.size());
        return OperationFactureDTOList;*/
		List<OperationFactureEntity> operationFactureEntityList = operationFactureRepository.findAll();
		List<OperationFactureDTO> operationFactureDTOList = new ArrayList<>();
		for (OperationFactureEntity operationFactureEntity : operationFactureEntityList){
			OperationFactureDTO operationFactureDTO = operationFactureMapper.fromEntity(operationFactureEntity);
			if (operationFactureEntity.getElementFactureEntity().getId() != null){
				operationFactureDTO.setElementFactureId(operationFactureEntity.getElementFactureEntity().getId());
			}
			if (operationFactureEntity.getCompteUtilisateurSaisiParId() != null){
				operationFactureDTO.setCompteUtilisateurSaisiParId(operationFactureEntity.getCompteUtilisateurSaisiParId());
			}
			operationFactureDTOList.add(operationFactureDTO);
		}
		log.info("findAll() - {} operationFactureEntityList found", operationFactureDTOList.size());
		return operationFactureDTOList;
    }

    @Override
    public OperationFactureDTO updateOperationFacture(OperationFactureDTO operationFactureDTO) throws Exception {

		// OperationFactureDTO object should not be null
		if (operationFactureDTO == null) {
			throw new Exception("Failed to update OperationFacture : provided OperationFactureDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(operationFactureDTO);

            Long operationFactureDTOId = operationFactureDTO.getId();
            OperationFactureEntity operationFactureEntity = operationFactureRepository.findById(operationFactureDTOId).orElse(null);

            if (operationFactureEntity == null) {
				throw new Exception(String.format("Failed to update OperationFacture : OperationFacture with id %d not found !", operationFactureDTOId));
			} else {
				
				// Copy attributes
				operationFactureEntity.setId(operationFactureDTO.getId());
				operationFactureEntity.setDateOperation(operationFactureDTO.getDateOperation());
				operationFactureEntity.setNatureOperation(operationFactureDTO.getNatureOperation());
				operationFactureEntity.setCommentaire(operationFactureDTO.getCommentaire());
				operationFactureEntity.setModePaiement(operationFactureDTO.getModePaiement());
				operationFactureEntity.setReference(operationFactureDTO.getReference());
				operationFactureEntity.setMontantAPercevoir(operationFactureDTO.getMontantAPercevoir());
				operationFactureEntity.setMontantPercu(operationFactureDTO.getMontantPercu());
				operationFactureEntity.setReliquat(operationFactureDTO.getReliquat());
				operationFactureEntity.setFraisAnnulation(operationFactureDTO.getFraisAnnulation());
				operationFactureEntity.setDateSuppression(operationFactureDTO.getDateSuppression());
				//operationFactureEntity.setOperationFactureList(operationFactureDTO.getOperationFactureList());

				
				// From template : service-impl-control-non-feign-client-01-template-java.tpl
				// Set optional foreign key OperationFactureEntity
				OperationFactureDTO operationFactureDTOOperationAnnulee = operationFactureService.findOperationFactureById(operationFactureDTO.getOperationFactureId());
				if (operationFactureDTOOperationAnnulee != null) {
					operationFactureEntity.setOperationAnnuleeEntity(operationFactureMapper.toEntity(operationFactureDTOOperationAnnulee));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key CompteUtilisateurEntity
				CompteUtilisateurDTO compteUtilisateurDTOSaisiPar = null;
				if (compteUtilisateurFeignClient != null) {
					Long compteUtilisateurSaisiParId = operationFactureDTO.getCompteUtilisateurSaisiParId();
					compteUtilisateurDTOSaisiPar = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurSaisiParId).getBody();
					if (compteUtilisateurDTOSaisiPar != null) {
						operationFactureEntity.setCompteUtilisateurSaisiParId(compteUtilisateurSaisiParId);
					} else {
						throw new Exception(String.format("Failed to update OperationFactureEntity : CompteUtilisateur with id %d not found !", compteUtilisateurSaisiParId));
					}
				} else {
					throw new Exception(String.format("Failed to update OperationFactureEntity : CompteUtilisateur feign client not loaded !"));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ElementFactureEntity
				Long elementFactureId = operationFactureDTO.getElementFactureId();
				ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementFactureId);
				if (elementFactureDTO != null) {
					operationFactureEntity.setElementFactureEntity(elementFactureMapper.toEntity(elementFactureDTO));
				} else {
					throw new Exception(String.format("Failed to update OperationFactureEntity : ElementFacture with id %d not found !", elementFactureId));
				}

				// Start user code
				
				// End user code
                
                OperationFactureEntity updatedOperationFactureEntity = operationFactureRepository.save(operationFactureEntity);
                log.info("update() - OperationFactureEntity with id {} updated successfully", updatedOperationFactureEntity.getId());

				// Start user code
				
				// End user code

                return operationFactureMapper.fromEntity(updatedOperationFactureEntity);
            }
        }
    }

    @Override
    public void deleteOperationFacture(Long id) {
        if (id != null) {
            OperationFactureEntity operationFactureEntity = operationFactureRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("OperationFacture with id " + id + " not found"));
            operationFactureRepository.delete(operationFactureEntity);
            log.info("delete() - OperationFacture with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete OperationFacture. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findOperationFactureById(id) != null;
    }
	
	@Override
	public void checkFields(OperationFactureDTO operationFactureDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		/*if (operationFactureDTO.getId() == null) {
			throw new Exception("Attribute Id of operationFactureDTO should not be null !");
		}*/

		// Check DateOperation
		if (operationFactureDTO.getDateOperation() == null) {
			throw new Exception("Attribute DateOperation of operationFactureDTO should not be null !");
		}

		// Check NatureOperation
		if (operationFactureDTO.getNatureOperation() == null) {
			throw new Exception("Attribute NatureOperation of operationFactureDTO should not be null !");
		}

		// Check ModePaiement
		if (operationFactureDTO.getModePaiement() == null) {
			throw new Exception("Attribute ModePaiement of operationFactureDTO should not be null !");
		}

		// Check MontantAPercevoir
		if (operationFactureDTO.getMontantAPercevoir() == null) {
			throw new Exception("Attribute MontantAPercevoir of operationFactureDTO should not be null !");
		}

		// Check MontantPercu
		if (operationFactureDTO.getMontantPercu() == null) {
			throw new Exception("Attribute MontantPercu of operationFactureDTO should not be null !");
		}

		// Check Reliquat
		if (operationFactureDTO.getReliquat() == null) {
			throw new Exception("Attribute Reliquat of operationFactureDTO should not be null !");
		}

		// Check compteUtilisateurSaisiParId
		if (operationFactureDTO.getCompteUtilisateurSaisiParId() == null) {
			throw new Exception("Attribute compteUtilisateurSaisiParId of operationFactureDTO should not be null !");
		}

		// Check elementFactureId
		if (operationFactureDTO.getElementFactureId() == null) {
			throw new Exception("Attribute elementFactureId of operationFactureDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
	// Start user code
	@Override
	public List<OperationFactureDTO> createOperationFactureGrouped(List<OperationFactureDTO> operationFactureDTOList) throws Exception {
	//	areMatriculesSame(operationFactureDTOList);
		List<OperationFactureDTO> operationFactureDTOS = new ArrayList<>();
		for (OperationFactureDTO operationFacture : operationFactureDTOList) {
			operationFactureDTOS.add(createOperationFacture(operationFacture));
		}
		return operationFactureDTOS;
	}

	@Override
	public Page<OperationFactureDTO> findAllOperationFacture(Pageable pageable) {
		return null;
	}

	/*@Override
	public Map<String, Object> getAdditionalData() {
		return Map.of();
	}*/

	public Page<Map<String, Object>> getAdditionalData(Pageable pageable) {
		Page<Object[]> operations = operationFactureRepository.findAllOperations(pageable);
		return operations.map(this::mapToOperationFactureDTO);
	}

	@Override
	public List<Map<String, Object>> findByModePaiements(List<String> modePaiements) {
		List<Object[]> operations = operationFactureRepository.findOpByModePayment(modePaiements);
		return operations.stream()
				.map(this::mapToOperationFactureDTO)
				.collect(Collectors.toList());
	}

	@Override
	public List<Map<String, Object>> findByNatureOperations(List<String> natureOperations) {
		List<Object[]> operations = operationFactureRepository.findOpByNatureOp(natureOperations);
		return operations.stream()
				.map(this::mapToOperationFactureDTO)
				.collect(Collectors.toList());
	}

	public static <T> Page<T> convertListToPage(List<T> list, Pageable pageable) {
		int startIdx = (int) pageable.getOffset();
		int endIdx = Math.min(startIdx + pageable.getPageSize(), list.size());

		List<T> sublist = list.subList(startIdx, endIdx);

		return new PageImpl<>(sublist, pageable, list.size());}

	public static <T> List<T> intersectionListImpl(List<T>... lists) {
		if (lists == null || lists.length == 0) {
			return new ArrayList<>();
		}

		// Recherche de la première liste non nulle
		List<T> referenceList = null;
		for (List<T> list : lists) {
			if (list != null) {
				referenceList = list;
				break;
			}
		}


		// Si toutes les listes sont nulles, retourner une liste vide
		if (referenceList == null) {
			return new ArrayList<>();
		}

		// Convertir les listes en ensembles
		List<Set<T>> sets = new ArrayList<>();
		for (List<T> list : lists) {
			if (list != null) {
				sets.add(new HashSet<>(list));
			}
		}

		// Créer un ensemble à partir des éléments de la première liste non nulle
		Set<T> intersectionSet = new HashSet<>(referenceList);

		// Calculer l'intersection avec les autres ensembles non nuls
		for (Set<T> set : sets) {
			if (set == null) {
				continue; // Ignorer les ensembles nuls
			}

			// Ignorer les ensembles qui sont devenus vides
			if (intersectionSet.isEmpty()) {
				break;
			}

			intersectionSet.retainAll(set);
		}

		// Convertir l'ensemble en liste
		return new ArrayList<>(intersectionSet);
	}

	@Override
	public List<Map<String, Object>> searchBetweenDateOperation(String dateOpMin, String dateOpMax) throws ParseException {
		boolean b = isDate(dateOpMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateOpMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		if (dateOpMax != null && dateOpMin != null) {

			Date dateMin = (dateOpMin != null) ? sdf.parse(dateOpMin) : sdf.parse(minDate);
			Date dateMax = (dateOpMax != null) ? sdf.parse(dateOpMax) : sdf.parse(maxDate);
			if (dateMin.after(dateMax)) {
				return null;
			}
		}
		//	if (b == true && b1 == true) {
		List<Object[]> operations = operationFactureRepository.findOpBetweenDateOp(dateOpMin,dateOpMax);
		return operations.stream()
				.map(this::mapToOperationFactureDTO)
				.collect(Collectors.toList());


	}

	public static boolean isDate(String dateStr, String dateFormat) {
		if (StringUtils.isEmpty(dateStr)) {
			return false;
		}

		SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		try {
			// Essayez de convertir la chaîne en date
			Date date = sdf.parse(dateStr);
			return true; // La conversion a réussi, donc la chaîne est une date valide
		} catch (ParseException e) {
			return false; // La conversion a échoué, donc la chaîne n'est pas une date valide
		}
	}

	@Override
	public List<Map<String, Object>> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat) {
		List<Object[]> operations = operationFactureRepository.findOpBetweenReliquat(minReliquat,maxReliquat);
		return operations.stream()
				.map(this::mapToOperationFactureDTO)
				.collect(Collectors.toList());
	}

	@Override
	public Page<Map<String, Object>> advancedFilter(List<String> modePaiements, List<String> natureOperations, String dateOpMin, String dateOpMax, BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException {
		List<Map<String, Object>> result1 = (minReliquat != null || maxReliquat != null)
				? filterBetweenReliquats(minReliquat, maxReliquat)
				: null;
		List<Map<String, Object>> result2 = (modePaiements != null) ? findByModePaiements(modePaiements) : null;
		List<Map<String, Object>> result3 = (natureOperations != null) ? findByNatureOperations(natureOperations) : null;
		List<Map<String, Object>> result4 = (dateOpMin != null || dateOpMax != null) ? searchBetweenDateOperation(dateOpMin,dateOpMax) : null;

		// intersection des resultats
		List<Map<String, Object>> finalResult = intersectionListImpl(result1, result2, result3, result4);
		Page<Map<String, Object>> test = convertListToPage(finalResult,pageable);

		return new PageImpl<>(test.getContent(), pageable, test.getTotalElements());
	}

	private Map<String, Object> mapToOperationFactureDTO(Object[] operation) {
		Map<String, Object> operationFactureDTO = new HashMap<>();
		// Mapper les données de l'opération à votre DTO
		operationFactureDTO.put("dateOperation", (Date) operation[0]); // Date Paiement
		operationFactureDTO.put("modePaiement", ModePaiement.valueOf((String) operation[1])); // Mode de paiement
		operationFactureDTO.put("reference", (String) operation[2]); // Référence Paiement
		operationFactureDTO.put("natureOperation", NatureOperation.valueOf((String) operation[3])); // Motif Paiement (Commentaire)
		operationFactureDTO.put("fraisAnnulation", (BigDecimal) operation[4]); // Frais Annulation
		operationFactureDTO.put("montantAPercevoir", (BigDecimal) operation[5]); // Montant à percevoir
		operationFactureDTO.put("montantPercu", (BigDecimal) operation[6]); // Montant perçu
		operationFactureDTO.put("reliquat", (BigDecimal) operation[7]); // Reliquat

		// Ajoutez la désignation à votre DTO
		String designation = getDesignation(operation); // Méthode pour récupérer la désignation
		operationFactureDTO.put("designation", designation);

		return operationFactureDTO;
	}

	private String getDesignation(Object[] operation) {
		// Vous devez implémenter la logique pour récupérer la désignation
		// Par exemple, si la désignation se trouve dans le 9ème élément de votre tableau d'opération
		return (String) operation[8];
	}


	public void areMatriculesSame(List<OperationFactureDTO> operationFactureDTOList) throws Exception {
			// Check if all matricule values are the same
			String firstMatricule = operationFactureDTOList.get(0).getMatricule();
			for (OperationFactureDTO operationFacture : operationFactureDTOList) {
				// Check elementFactureId is null
				if (operationFacture.getMatricule() == null) {
					throw new Exception("matricule ne doit pas etre null !");
				}
				if (!operationFacture.getMatricule().equals(firstMatricule)) {
					throw new Exception("Veuillez choisir les factures d'un même matricule");
				}
				if(apprenantFeignClient.findApprenantByMatricule(operationFacture.getMatricule()) == null){
					throw new Exception("le matricule  "+operationFacture.getMatricule()+" n'existe pas ");
				}
			}
	}
	// End user code

	// Start user code
	@Override
	public List<OperationFactureDTO> filterOperationsByReliquat(BigDecimal minReliquat, BigDecimal maxReliquat) {
		List<OperationFactureEntity> operationFactureEntityList = operationFactureRepository.findAll();
		List<OperationFactureDTO> list = new ArrayList<>();
		for (OperationFactureEntity operationFactureEntity : operationFactureEntityList) {
			OperationFactureDTO operationFactureDTO = findOperationFactureById(operationFactureEntity.getId());
			list.add(operationFactureDTO);
		}

		if (maxReliquat.doubleValue() > minReliquat.doubleValue()){
			return list.stream()
					.filter(operation ->
							operation.getReliquat().compareTo(minReliquat) >= 0 && operation.getReliquat().compareTo(maxReliquat) <= 0)
					.collect(Collectors.toList());

		}
		else {
			return list.stream()
					.filter(operation ->
							operation.getReliquat().compareTo(maxReliquat) >= 0 && operation.getReliquat().compareTo(minReliquat) <= 0)
					.collect(Collectors.toList());
		}
	}
	// End user code


}
