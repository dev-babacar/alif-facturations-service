package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ElementFactureDTO;
import net.atos.alif.dto.FactureDTO;
import net.atos.alif.clients.dto.DeviseDTO;
import net.atos.alif.clients.dto.ApprenantDTO;
import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.entities.*;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.enums.ModeGeneration;
import net.atos.alif.enums.NatureFacture;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;
import net.atos.alif.mappers.ElementFactureMapper;
import net.atos.alif.mappers.FactureMapper;
import net.atos.alif.mappers.OperationFactureMapper;
import net.atos.alif.repository.ElementFactureRepository;
import net.atos.alif.repository.FactureRepository;
import net.atos.alif.services.ElementFactureService;
import net.atos.alif.repository.OperationFactureRepository;
import net.atos.alif.services.FactureService;

import net.atos.alif.clients.DeviseFeignClient;
import net.atos.alif.clients.ApprenantFeignClient;

import org.apache.commons.lang.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.stereotype.Service;


import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Service implementation for mapping {@link FactureService}
 */
@Slf4j
@Service
public class FactureServiceImpl implements FactureService {

	@Autowired
	private FactureRepository factureRepository;

	private static final String maxDate = "9999-12-31";
	private static final String minDate = "0001-01-01";
	@Autowired
	private ElementFactureRepository elementFactureRepository;

	@Autowired
	private ElementFactureService elementFactureService;

	@Autowired
	private FactureMapper factureMapper;

	@Autowired
	private DeviseFeignClient deviseFeignClient;

	@Autowired
	private ApprenantFeignClient apprenantFeignClient;


	@Autowired
	private ElementFactureMapper elementFactureMapper;
	@Autowired
	private OperationFactureMapper operationFactureMapper;
	@Autowired
	private OperationFactureRepository operationFactureRepository;



	@Override
	public FactureDTO createFacture(FactureDTO factureDTO) throws Exception {

		// FactureDTO object should not be null
		if (factureDTO == null) {
			throw new Exception("Failed to create Facture : provided FactureDTO is null !");
		} else {
			FactureEntity factureEntity = factureMapper.toEntity(factureDTO);

			// Control the object's fields
			checkFields(factureDTO);

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key DeviseEntity
			DeviseDTO deviseDTO = null;
			if (deviseFeignClient != null) {
				Long deviseId = factureDTO.getDeviseId();
				deviseDTO = deviseFeignClient.findDeviseById(deviseId).getBody();
				if (deviseDTO != null) {
					factureEntity.setDeviseId(deviseId);
				} else {
					throw new Exception(
							String.format("Failed to create FactureEntity : Devise with id %d not found !", deviseId));
				}
			} else {
				throw new Exception(String.format("Failed to create FactureEntity : Devise feign client not loaded !"));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key ApprenantEntity
			ApprenantDTO apprenantDTO = null;
			if (apprenantFeignClient != null) {
				Long apprenantId = factureDTO.getApprenantId();
				apprenantDTO = apprenantFeignClient.findApprenantById(apprenantId).getBody();
				if (apprenantDTO != null) {
					factureEntity.setApprenantId(apprenantId);
				} else {
					throw new Exception(String
							.format("Failed to create FactureEntity : Apprenant with id %d not found !", apprenantId));
				}
			} else {
				throw new Exception(
						String.format("Failed to create FactureEntity : Apprenant feign client not loaded !"));
			}

			// Start user code

			// End user code

			FactureEntity createdFactureEntity = factureRepository.save(factureEntity);
			log.info("save() - Facture with id {} created successfully", createdFactureEntity.getId());

			// Start user code

			// End user code

			return factureMapper.fromEntity(createdFactureEntity);
		}
	}

	@Override
	public FactureDTO findFactureById(Long id) {
		if (id != null) {
			Optional<FactureEntity> optionalFactureEntity = factureRepository.findById(id);
			if (optionalFactureEntity.isPresent()) {
				List<ElementFactureEntity> elementFactureEntityList = optionalFactureEntity.get()
						.getElementFactureList();
				List<ElementFactureDTO> elementFactureDTOList = new ArrayList<>();
				for (ElementFactureEntity elementFactureEntity : elementFactureEntityList) {
					ElementFactureDTO elementFactureDTO = elementFactureMapper.fromEntity(elementFactureEntity);
					if (elementFactureEntity.getClasseId() != null) {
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
					List<OperationFactureEntity> operationFactureEntityList = elementFactureEntity
							.getOperationFactureList();
					List<OperationFactureDTO> operationFactureDTOList = new ArrayList<>();
					for (OperationFactureEntity operationFactureEntity : operationFactureEntityList) {
						OperationFactureDTO operationFactureDTO = operationFactureMapper
								.fromEntity(operationFactureEntity);
						if (operationFactureEntity.getElementFactureEntity().getId() != null) {
							operationFactureDTO
									.setElementFactureId(operationFactureEntity.getElementFactureEntity().getId());
						}
						if (operationFactureEntity.getCompteUtilisateurSaisiParId() != null) {
							operationFactureDTO.setCompteUtilisateurSaisiParId(
									operationFactureEntity.getCompteUtilisateurSaisiParId());
						}
						operationFactureDTOList.add(operationFactureDTO);
					}
					elementFactureDTO.setOperationFactureList(operationFactureDTOList);
					elementFactureDTOList.add(elementFactureDTO);
				}
				FactureDTO factureDTO = factureMapper.fromEntity(optionalFactureEntity.get());
				factureDTO.setElementFactureList(elementFactureDTOList);
				factureDTO.setApprenant(
						apprenantFeignClient.findApprenantById(optionalFactureEntity.get().getApprenantId()).getBody());
				return factureDTO;
			}
		}
		return null;
	}

	@Override
	public List<FactureDTO> findAllFactures() {
		List<FactureEntity> factures = factureRepository.findAll();
		log.info("findAllCandidats() - Found {} Candidat ", factures.size());

		List<FactureDTO> factureDTOList = new ArrayList<>();
		for (FactureEntity facture : factures) {
			if (facture.getDateSuppression() == null) {
				FactureDTO factureDTO = findFactureById(facture.getId());
				factureDTOList.add(factureDTO);
			}
		}

		return factureDTOList;

	}

	@Override
	public FactureDTO updateFacture(FactureDTO factureDTO) throws Exception {

		// FactureDTO object should not be null
		if (factureDTO == null) {
			throw new Exception("Failed to update Facture : provided FactureDTO is null !");
		} else {

			// Control the object's fields
			checkFields(factureDTO);

			Long factureDTOId = factureDTO.getId();
			FactureEntity factureEntity = factureRepository.findById(factureDTOId).orElse(null);

			if (factureEntity == null) {
				throw new Exception(
						String.format("Failed to update Facture : Facture with id %d not found !", factureDTOId));
			} else {

				// Copy attributes
				factureEntity.setId(factureDTO.getId());
				factureEntity.setNumero(factureDTO.getNumero());
				factureEntity.setMontant(factureDTO.getMontant());
				factureEntity.setRemise(factureDTO.getRemise());
				factureEntity.setNatureFacture(factureDTO.getNatureFacture());
				factureEntity.setModeGeneration(factureDTO.getModeGeneration());
				factureEntity.setStatutFacture(factureDTO.getStatutFacture());
				factureEntity.setStatutPaiement(factureDTO.getStatutPaiement());
				factureEntity.setDateEmission(factureDTO.getDateEmission());
				factureEntity.setDateEcheance(factureDTO.getDateEcheance());
				factureEntity.setDateSuppression(factureDTO.getDateSuppression());
				// factureEntity.setElementFactureList(factureDTO.getElementFactureList());

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key DeviseEntity
				DeviseDTO deviseDTO = null;
				if (deviseFeignClient != null) {
					Long deviseId = factureDTO.getDeviseId();
					deviseDTO = deviseFeignClient.findDeviseById(deviseId).getBody();
					if (deviseDTO != null) {
						factureEntity.setDeviseId(deviseId);
					} else {
						throw new Exception(String
								.format("Failed to update FactureEntity : Devise with id %d not found !", deviseId));
					}
				} else {
					throw new Exception(
							String.format("Failed to update FactureEntity : Devise feign client not loaded !"));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key ApprenantEntity
				ApprenantDTO apprenantDTO = null;
				if (apprenantFeignClient != null) {
					Long apprenantId = factureDTO.getApprenantId();
					apprenantDTO = apprenantFeignClient.findApprenantById(apprenantId).getBody();
					if (apprenantDTO != null) {
						factureEntity.setApprenantId(apprenantId);
					} else {
						throw new Exception(String.format(
								"Failed to update FactureEntity : Apprenant with id %d not found !", apprenantId));
					}
				} else {
					throw new Exception(
							String.format("Failed to update FactureEntity : Apprenant feign client not loaded !"));
				}

				// Start user code

				// End user code

				FactureEntity updatedFactureEntity = factureRepository.save(factureEntity);
				log.info("update() - FactureEntity with id {} updated successfully", updatedFactureEntity.getId());

				// Start user code

				// End user code

				return factureMapper.fromEntity(updatedFactureEntity);
			}
		}
	}

	@Override
	public void deleteFacture(Long id) {
		if (id != null) {
			FactureEntity factureEntity = factureRepository.findById(id)
					.orElseThrow(() -> new EntityNotFoundException("Facture with id " + id + " not found"));
			factureRepository.delete(factureEntity);
			log.info("delete() - Facture with id {} deleted successfully", id);
		} else {
			log.error("delete() - Failed to delete Facture. Id is null");
		}
	}

	@Override
	public boolean existsById(Long id) {
		return findFactureById(id) != null;
	}

	@Override
	public void checkFields(FactureDTO factureDTO) throws Exception {

		// Check all the mandatory fields should be set

		// Check Id
/*		if (factureDTO.getId() == null) {
			throw new Exception("Attribute Id of factureDTO should not be null !");
		}*/

		// Check Numero
		if (factureDTO.getNumero() == null) {
			throw new Exception("Attribute Numero of factureDTO should not be null !");
		}

		// Check Montant
		if (factureDTO.getMontant() == null) {
			throw new Exception("Attribute Montant of factureDTO should not be null !");
		}

		// Check Remise
		if (factureDTO.getRemise() == null) {
			throw new Exception("Attribute Remise of factureDTO should not be null !");
		}

		// Check NatureFacture
		if (factureDTO.getNatureFacture() == null) {
			throw new Exception("Attribute NatureFacture of factureDTO should not be null !");
		}

		// Check ModeGeneration
		if (factureDTO.getModeGeneration() == null) {
			throw new Exception("Attribute ModeGeneration of factureDTO should not be null !");
		}

		// Check StatutFacture
		if (factureDTO.getStatutFacture() == null) {
			throw new Exception("Attribute StatutFacture of factureDTO should not be null !");
		}

		// Check StatutPaiement
		if (factureDTO.getStatutPaiement() == null) {
			throw new Exception("Attribute StatutPaiement of factureDTO should not be null !");
		}

		// Check DateEmission
		if (factureDTO.getDateEmission() == null) {
			throw new Exception("Attribute DateEmission of factureDTO should not be null !");
		}

		// Check DateEcheance
		if (factureDTO.getDateEcheance() == null) {
			throw new Exception("Attribute DateEcheance of factureDTO should not be null !");
		}

		// Check deviseId
		if (factureDTO.getDeviseId() == null) {
			throw new Exception("Attribute deviseId of factureDTO should not be null !");
		}

		// Check apprenantId
		if (factureDTO.getApprenantId() == null) {
			throw new Exception("Attribute apprenantId of factureDTO should not be null !");
		}

		// TODO Check all the unique values
	}

	// Start user code
	@Override
	public Page<FactureDTO> findAllMontantTotalPercuOperationFacture(Pageable pageable) {
		Page<Object[]> results = factureRepository.findAllMontantTotalPercuOperationFactureNative(pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}

	@NotNull
	private List<FactureDTO> getFactureDTOSByList(List<Object[]> results) {
		List<FactureDTO> factureDTOS = new ArrayList<>();
		BigDecimal reliquat;
		BigDecimal total;
		for (Object[] result : results) {
			FactureEntity factureEntity = new FactureEntity();
			factureEntity.setId(Long.valueOf(String.valueOf((BigInteger) result[0])));
			factureEntity.setNumero((String) result[1]);
			factureEntity.setMontant((BigDecimal) result[2]);
			factureEntity.setRemise((BigDecimal) result[3]);
			factureEntity.setDateEcheance((Date) result[4]);
			factureEntity.setDateEmission((Date) result[5]);
			factureEntity.setStatutFacture(StatutFacture.valueOf(String.valueOf(result[6])));
			factureEntity.setStatutPaiement(StatutPaiement.valueOf(String.valueOf(result[7])));

			reliquat = (BigDecimal) (result[15]);
			total = factureEntity.getMontant();
			// Si reliquat égal a zero c'est payer
			if (reliquat.compareTo(BigDecimal.ZERO) == 0 && ((BigDecimal) result[14]).compareTo(BigDecimal.ZERO) != 0) {
				factureEntity.setStatutPaiement(StatutPaiement.PAYE);
			}
			// Si reliquat est supérieur a zero et montantApayer supérieur a reliquat c'est
			// paiement en cours
			else if (total.compareTo(reliquat) > 0 && reliquat.compareTo(BigDecimal.ZERO) != 0) {
				factureEntity.setStatutPaiement(StatutPaiement.EN_COURS);
			}
			// si montant-percu est égal a zero c'est Non payer
			if (((BigDecimal) result[14]).compareTo(BigDecimal.ZERO) == 0 && reliquat.compareTo(BigDecimal.ZERO) == 0) {
				factureEntity.setStatutPaiement(StatutPaiement.NON_PAYE);
			}

			factureEntity.setModeGeneration(ModeGeneration.valueOf(String.valueOf(result[8])));
			factureEntity.setNatureFacture(NatureFacture.valueOf(String.valueOf(result[9])));
			factureEntity.setDateSuppression((Date) result[10]);
			factureEntity.setDeviseId(Long.valueOf(String.valueOf((BigInteger) result[11])));
			factureEntity.setApprenantId(Long.valueOf(String.valueOf((BigInteger) result[12])));
			ApprenantDTO apprenantDTO = apprenantFeignClient
					.findApprenantById(Long.valueOf(String.valueOf((BigInteger) result[12]))).getBody();
			// Créez un objet FactureDTO et mappez-le depuis FactureEntity
			FactureDTO factureDTO = factureMapper.fromEntity(factureEntity);
			factureDTO.setMontantTotalPercu((BigDecimal) result[14]); // La somme de MONTANT_PERCU
			factureDTO.setReliquat((BigDecimal) result[15]);
			factureDTO.setApprenant(apprenantDTO);
			// factureDTO.setNumeroByMTPANDRLQ((String) result[1]);
			List<ElementFactureDTO> elementFactureDTOList = new ArrayList<>();

			if (result[16] instanceof BigInteger) {
				// Handle the case where result[16] is a single BigInteger
				Long elementId = ((BigInteger) result[16]).longValue();
				ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementId);
				elementFactureDTOList.add(elementFactureDTO);
			} else if (result[16] instanceof Long[]) {
				// Handle the case where result[16] is an array of Long
				Long[] elementIds = (Long[]) result[16];
				for (Long elementId : elementIds) {
					ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementId);
					elementFactureDTOList.add(elementFactureDTO);
				}
			} else {
				// Handle other cases or throw an exception if needed
				throw new RuntimeException("Unexpected type for result[16]: " + result[16].getClass());
			}

			factureDTO.setElementFactureList(elementFactureDTOList);

			try {
				updateFactureUnique(factureDTO);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}

			factureDTOS.add(factureDTO);
		}
		return factureDTOS;
	}

	@NotNull
	private List<FactureDTO> getFactureDTOS(Page<Object[]> results) {
		List<FactureDTO> factureDTOS = new ArrayList<>();
		BigDecimal reliquat;
		BigDecimal total;
		for (Object[] result : results.getContent()) {
			FactureEntity factureEntity = new FactureEntity();
			factureEntity.setId(Long.valueOf(String.valueOf((BigInteger) result[0])));
			factureEntity.setNumero((String) result[1]);
			factureEntity.setMontant((BigDecimal) result[2]);
			factureEntity.setRemise((BigDecimal) result[3]);
			factureEntity.setDateEcheance((Date) result[4]);
			factureEntity.setDateEmission((Date) result[5]);
			factureEntity.setStatutFacture(StatutFacture.valueOf(String.valueOf(result[6])));
			factureEntity.setStatutPaiement(StatutPaiement.valueOf(String.valueOf(result[7])));

			reliquat = (BigDecimal) (result[15]);
			total = factureEntity.getMontant();
			// Si reliquat égal a zero c'est payer
			if (reliquat.compareTo(BigDecimal.ZERO) == 0 && ((BigDecimal) result[14]).compareTo(BigDecimal.ZERO) != 0) {
				factureEntity.setStatutPaiement(StatutPaiement.PAYE);
			}
			// Si reliquat est supérieur a zero et montantApayer supérieur a reliquat c'est
			// paiement en cours
			else if (total.compareTo(reliquat) > 0 && reliquat.compareTo(BigDecimal.ZERO) != 0) {
				factureEntity.setStatutPaiement(StatutPaiement.EN_COURS);
			}
			// si montant-percu est égal a zero c'est Non payer
			if (((BigDecimal) result[14]).compareTo(BigDecimal.ZERO) == 0 && reliquat.compareTo(BigDecimal.ZERO) == 0) {
				factureEntity.setStatutPaiement(StatutPaiement.NON_PAYE);
			}

			factureEntity.setModeGeneration(ModeGeneration.valueOf(String.valueOf(result[8])));
			factureEntity.setNatureFacture(NatureFacture.valueOf(String.valueOf(result[9])));
			factureEntity.setDateSuppression((Date) result[10]);
			factureEntity.setDeviseId(Long.valueOf(String.valueOf((BigInteger) result[11])));
			factureEntity.setApprenantId(Long.valueOf(String.valueOf((BigInteger) result[12])));
			ApprenantDTO apprenantDTO = apprenantFeignClient
					.findApprenantById(Long.valueOf(String.valueOf((BigInteger) result[12]))).getBody();
			// Créez un objet FactureDTO et mappez-le depuis FactureEntity
			FactureDTO factureDTO = factureMapper.fromEntity(factureEntity);
			factureDTO.setMontantTotalPercu((BigDecimal) result[14]); // La somme de MONTANT_PERCU
			factureDTO.setReliquat((BigDecimal) result[15]);
			factureDTO.setApprenant(apprenantDTO);
			// factureDTO.setNumeroByMTPANDRLQ((String) result[1]);
			List<ElementFactureDTO> elementFactureDTOList = new ArrayList<>();

			if (result[16] instanceof BigInteger) {
				// Handle the case where result[16] is a single BigInteger
				Long elementId = ((BigInteger) result[16]).longValue();
				ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementId);
				elementFactureDTOList.add(elementFactureDTO);
			} else if (result[16] instanceof Long[]) {
				// Handle the case where result[16] is an array of Long
				Long[] elementIds = (Long[]) result[16];
				for (Long elementId : elementIds) {
					ElementFactureDTO elementFactureDTO = elementFactureService.findElementFactureById(elementId);
					elementFactureDTOList.add(elementFactureDTO);
				}
			} else {
				// Handle other cases or throw an exception if needed
				throw new RuntimeException("Unexpected type for result[16]: " + result[16].getClass());
			}

			factureDTO.setElementFactureList(elementFactureDTOList);

			try {
				updateFactureUnique(factureDTO);
			} catch (Exception e) {
				throw new RuntimeException(e);
			}

			factureDTOS.add(factureDTO);
		}
		return factureDTOS;
	}

	/*
	 * public Page<Object> findAllMontantTotalPercuOperationFacture(Pageable
	 * pageable) {
	 * Page<Object> results =
	 * factureRepository.findAllMontantTotalPercuOperationFactureNative(pageable);
	 * if (results.getContent() != null) {
	 * BigDecimal reliquat;
	 * BigDecimal total;
	 * List<FactureDTO> factureDTOS = new ArrayList<>();
	 * for (Object[] result : results) {
	 * FactureEntity factureEntity = new FactureEntity();
	 * factureEntity.setId(Long.valueOf(String.valueOf((BigInteger) result[0])));
	 * factureEntity.setNumero((String) result[1]);
	 * factureEntity.setMontant((BigDecimal) result[2]);
	 * factureEntity.setRemise((BigDecimal) result[3]);
	 * factureEntity.setDateEcheance((Date) result[4]);
	 * factureEntity.setDateEmission((Date) result[5]);
	 * factureEntity.setStatutFacture(StatutFacture.valueOf(String.valueOf(result[6]
	 * )));
	 * factureEntity.setStatutPaiement(StatutPaiement.valueOf(String.valueOf(result[
	 * 7])));
	 * 
	 * reliquat = (BigDecimal) (result[15]);
	 * total = factureEntity.getMontant();
	 * if (total.compareTo(reliquat) == 0) {
	 * factureEntity.setStatutPaiement(StatutPaiement.NON_PAYE);
	 * }
	 * if (total.compareTo(reliquat) > 0 && reliquat.compareTo(BigDecimal.ZERO) !=
	 * 0) {
	 * factureEntity.setStatutPaiement(StatutPaiement.EN_COURS);
	 * }
	 * if (reliquat.compareTo(BigDecimal.ZERO) == 0 && ((BigDecimal)
	 * result[14]).compareTo(BigDecimal.ZERO) != 0 ) {
	 * factureEntity.setStatutPaiement(StatutPaiement.PAYE);
	 * }
	 * 
	 * factureEntity.setModeGeneration(ModeGeneration.valueOf(String.valueOf(result[
	 * 8])));
	 * factureEntity.setNatureFacture(NatureFacture.valueOf(String.valueOf(result[9]
	 * )));
	 * factureEntity.setDateSuppression((Date) result[10]);
	 * factureEntity.setDeviseId(Long.valueOf(String.valueOf((BigInteger)
	 * result[11])));
	 * factureEntity.setApprenantId(Long.valueOf(String.valueOf((BigInteger)
	 * result[12])));
	 * 
	 * // Créez un objet FactureDTO et mappez-le depuis FactureEntity
	 * FactureDTO factureDTO = factureMapper.fromEntity(factureEntity);
	 * factureDTO.setMontantTotalPercu((BigDecimal) result[14]); // La somme de
	 * MONTANT_PERCU
	 * factureDTO.setReliquat((BigDecimal) result[15]);
	 * //factureDTO.setNumeroByMTPANDRLQ((String) result[1]);
	 * 
	 * try {
	 * updateFactureUnique(factureDTO);
	 * } catch (Exception e) {
	 * throw new RuntimeException(e);
	 * }
	 * factureDTOS.add(factureDTO);
	 * }
	 * results.toSet().add(factureDTOS);
	 * //return (Page<FactureDTO>) factureDTOS;
	 * }
	 * return results; // Renvoie une liste vide si l'ID est nul ou si les résultats
	 * ne sont pas trouvés.
	 * }
	 */

	public FactureDTO updateFactureUnique(FactureDTO factureDTO) throws Exception {

		// FactureDTO object should not be null
		if (factureDTO == null) {
			throw new Exception("Failed to update Facture : provided FactureDTO is null !");
		} else {

			// Control the object's fields
			checkFields(factureDTO);

			Long factureDTOId = factureDTO.getId();
			FactureEntity factureEntity = factureRepository.findById(factureDTOId).orElse(null);

			if (factureEntity == null) {
				throw new Exception(
						String.format("Failed to update Facture : Facture with id %d not found !", factureDTOId));
			} else {

				// Copy attributes
				factureEntity.setId(factureDTO.getId());
				factureEntity.setNumero(factureDTO.getNumero());
				factureEntity.setMontant(factureDTO.getMontant());
				factureEntity.setRemise(factureDTO.getRemise());
				factureEntity.setNatureFacture(factureDTO.getNatureFacture());
				factureEntity.setModeGeneration(factureDTO.getModeGeneration());
				factureEntity.setStatutFacture(factureDTO.getStatutFacture());
				factureEntity.setStatutPaiement(factureDTO.getStatutPaiement());
				factureEntity.setDateEmission(factureDTO.getDateEmission());
				factureEntity.setDateEcheance(factureDTO.getDateEcheance());
				factureEntity.setDateSuppression(factureDTO.getDateSuppression());

				// Start user code

				// End user code

				FactureEntity updatedFactureEntity = factureRepository.save(factureEntity);
				log.info("update() - FactureEntity with id {} updated successfully", updatedFactureEntity.getId());

				// Start user code

				// End user code

				return factureMapper.fromEntity(updatedFactureEntity);
			}
		}
	}

	@Override
	public void archiveFacture(Long id) {
		if (id != null) {
			FactureEntity factureEntity = factureRepository.findById(id)
					.orElseThrow(() -> new EntityNotFoundException("Facture with id " + id + " not found"));
			factureEntity.setDateSuppression(new Date());
			factureRepository.save(factureEntity);
			List<ElementFactureEntity> elementFactureEntityList = factureEntity.getElementFactureList();
			elementFactureEntityList.forEach(elementFactureEntity -> {
				elementFactureEntity.setDateSuppression(new Date());
				elementFactureRepository.save(elementFactureEntity);
				List<OperationFactureEntity> operationFactureList = elementFactureEntity.getOperationFactureList();
				operationFactureList.forEach(operationFactureEntity -> {
					operationFactureEntity.setDateSuppression(new Date());
					operationFactureRepository.save(operationFactureEntity);
				});
			});
			log.info("archive() - Facture with id {} archive successfully", factureEntity.getDateSuppression());
		} else {
			log.error("archive() - Failed to archive Facture. Id is null");
		}
	}




	@Override
	public Page<FactureDTO> filterByDate(String dateEmission, String dateEcheance, Pageable pageable) {
		Page<Object[]> results = factureRepository.filterBetweenTwoFactures(dateEmission, dateEcheance, pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}

	/**
	 * ON privilégie cette api pour la recherche standard
	 */

	/**
	 * ON privilégie cette api pour la recherche standard
	 */
	@Override
	public Page<FactureDTO> advancedSearch1(String critere, Pageable pageable) {

		String cr = critere.trim();

		Page<Object[]> results = factureRepository.rechercheStandard(cr, pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}

	// Start user code
	// une classe spécification spring data JPA qui permet de filtrer avec deux
	// dates
	/*private Specification<FactureEntity> filterSpec(String dateEmission, String dateEcheance) {
		return (Root<FactureEntity> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) -> {
			Predicate predicate = criteriaBuilder.conjunction();
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			if (dateEmission != null && dateEcheance != null) {

				try {
					Date filterDate1 = dateFormat.parse(dateEmission);
					Date filterDate2 = dateFormat.parse(dateEcheance);
					predicate = criteriaBuilder.and(
							predicate,
							criteriaBuilder.between(root.get("dateEmission"), filterDate1, filterDate2));
				} catch (ParseException e) {
					throw new RuntimeException(e);
				}
			} else if (dateEmission != null) {
				try {
					Date filterDate1 = dateFormat.parse(dateEmission);
					predicate = criteriaBuilder.and(
							predicate,
							criteriaBuilder.equal(root.get("dateEmission"), filterDate1));
				} catch (ParseException e) {
					throw new RuntimeException(e);
				}

			} else if (dateEcheance != null) {
				try {
					Date filterDate2 = dateFormat.parse(dateEcheance);
					predicate = criteriaBuilder.and(
							predicate,
							criteriaBuilder.equal(root.get("dateEcheance"), filterDate2));
				} catch (ParseException e) {
					throw new RuntimeException(e);
				}

			}
		}


		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}


		*//* logique pour obtenir la liste *//*;
		return CompletableFuture.completedFuture(dtos);
	}*/


			/*return predicate;
		};*/
	//}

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

	public static String formatDateString(String dateString) {
		SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
		SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd");

		try {
			Date date = inputFormat.parse(dateString);
			return outputFormat.format(date);
		} catch (ParseException e) {
			System.err.println("Erreur de parsing de la date : " + e.getMessage());
			return null;
		}
	}

	@Override
	public List<FactureDTO> searchByDateNaissance(String dateNaissance) {

		boolean b = isDate(dateNaissance, "yyyy-MM-dd");

		if (b == true) {
			List<Object[]> results = factureRepository.findFactureByBirthday(dateNaissance);
			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

			// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			return factureDTOS;
		} else
			dateNaissance = formatDateString(dateNaissance);
		List<Object[]> results = factureRepository.findFactureByBirthday(dateNaissance);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchByDateEmission(String dateEmission) {
		boolean b = isDate(dateEmission, "yyyy-MM-dd");
		if (b == true) {
			List<Object[]> results = factureRepository.findFactureByDateEmission(dateEmission);
			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

			// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			return factureDTOS;
		} else
			return null;
	}

	@Override
	public List<FactureDTO> searchByDateEcheance(String dateEcheance) {
		boolean b = isDate(dateEcheance, "yyyy-MM-dd");
		if (b == true) {
			List<Object[]> results = factureRepository.findFactureByDateEcheance(dateEcheance);

			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

			// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			return factureDTOS;
		} else
			return null;
	}

	@Override
	public Page<FactureDTO> filterBetweenReliquat(BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) {
		Page<Object[]> results = factureRepository.findAllFactureBetweenReliquat(minReliquat,maxReliquat,pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}

	/*@Override
	public List<FactureDTO> searchByReliquat(BigDecimal reliquat) {
		List<Object[]> results = factureRepository.searchByReliquat(reliquat);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}*/



	@Override
	public List<FactureDTO> searchByNom(String nom) {
		List<Object[]> results = factureRepository.findFactureByName(nom);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchByPrenom(String prenom) {
		List<Object[]> results = factureRepository.findFactureByFirstName(prenom);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchByNumeroFacture(String numero) {
		List<Object[]> results = factureRepository.findByNumeroIgnoreCase(numero);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchBycriteria(String matricule) {

		List<Object[]> results = factureRepository.findFactureByMatricule(matricule);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchByStatutPayment(StatutPaiement statutPaiement) {
		// ApprenantDTO apprenantDTO =
		// apprenantFeignClient.findApprenantByMatricule(matricule).getBody();
		List<Object[]> results = factureRepository.findByStatutPayment(statutPaiement);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		// return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
		/*
		 * Page<Object[]> results =
		 * factureRepository.findByStatutPaiement(statutPaiement,pageable);
		 * List<FactureDTO> factureDTOS = getFactureDTOS(results);
		 *
		 * return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		 */
	}

	@Override
	public Page<FactureDTO> searchByStatutPaiement(StatutPaiement statutPaiement,Pageable pageable) { // ,Pageable pageable


		  Page<Object[]> results =
		 factureRepository.findByStatutPaiement(statutPaiement,pageable);
		  List<FactureDTO> factureDTOS = getFactureDTOS(results);

		  return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());


	}

	@Override
	public Page<FactureDTO> findByStatutsPaiement(List<String> statutsPaiement, Pageable pageable) {
		Page<Object[]> results = factureRepository.findByStatutsPaiement(statutsPaiement,pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}
	//start implementation
	@Override
	public Page<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement, Pageable pageable) {
		Page<Object[]> results = factureRepository.findByStatutsPaiement(statutsPaiement,pageable);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results.getContent()); // Convertir le contenu en FactureDTO

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}
//end implementation
	/*@Override
	public List<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement) {
		return null;
	}*/

	@Override
	public List<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement) {
		List<Object[]> results = factureRepository.findByStatutsPaiements(statutsPaiement);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		return factureDTOS;
	}

	@Override
	public List<FactureDTO> findByStatutsFacture(List<String> statutsFacture) {
		List<Object[]> results = factureRepository.findByStatutsFacture(statutsFacture);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		return factureDTOS;
	}


	@Override

	public Page<FactureDTO> findByStatutsFacture(List<String> statutsFacture, Pageable pageable) {
		Page<Object[]> results = factureRepository.findByStatutsFacture(statutsFacture,pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	}



	@Override

	public List<FactureDTO> filterByStatutFacture(StatutFacture statutFacture) {

		List<Object[]> results = factureRepository.findByStatutFacture(statutFacture);
		List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

		//return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		return factureDTOS;
	}



	@Override
	public Page<FactureDTO> searchBetweenDateEcheance(String dateEcheanceMin, String dateEcheanceMax, Pageable pageable) throws ParseException {

		boolean b = isDate(dateEcheanceMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateEcheanceMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		if (dateEcheanceMax != null && dateEcheanceMin != null){

			Date dateMin = (dateEcheanceMin != null) ? sdf.parse(dateEcheanceMin) : sdf.parse(minDate);
			Date dateMax = (dateEcheanceMax != null) ? sdf.parse(dateEcheanceMax) : sdf.parse(maxDate);
			if(dateMin.after(dateMax)){
				return null;
			}
		}
		//if (b == true && b1 == true) {
			Page<Object[]> results = factureRepository.filterBetweenTwoDates(dateEcheanceMin, dateEcheanceMax, pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
	//	}
		/*else {

			if (dateEcheanceMin == null) {
				Page<Object[]> results = factureRepository.findFactureByDateEcheances(dateEcheanceMax, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);


				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			}
			if (dateEcheanceMax == null) {
				Page<Object[]> results = factureRepository.findFactureByDateEcheances(dateEcheanceMin, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);


				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			}


		}
		return null;*/

	}

	@Override
	public Page<FactureDTO> searchBetweenDateEmission(String dateEmissionMin, String dateEmissionMax, Pageable pageable) throws ParseException {
		/*boolean b = isDate(dateEmissionMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateEmissionMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		// Essayez de convertir la chaîne en date
		//if(dateEmissionMin!=null)
		*//*Date dateMin = dateValidator.isValidDate(dateEmissionMin,minDate) ;
		Date dateMax = dateValidator.isValidDate(dateEmissionMax,maxDate);*//*
		Date dateMin = (dateEmissionMin != null) ? sdf.parse(dateEmissionMin) : sdf.parse(minDate);
		Date dateMax = (dateEmissionMax != null) ? sdf.parse(dateEmissionMax) : sdf.parse(maxDate);
		if(dateMin.after(dateMax)){
			return null;
		}
		if (b == true && b1 == true) {
			Page<Object[]> results = factureRepository.filterBetweenTwoDates1(dateEmissionMin,dateEmissionMax,pageable);
			List<FactureDTO> factureDTOS = getFactureDTOS(results);

			return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			//return factureDTOS;
		}else {
			// Si l'une des dates est nulle, ajustez la requête en conséquence
			if (dateEmissionMin == null) {
				dateEmissionMin = minDate; // Ou une autre valeur par défaut appropriée
			}
			if (dateEmissionMax == null) {
				dateEmissionMax = maxDate; // Ou une autre valeur par défaut appropriée
			}
			Page<Object[]> results = factureRepository.filterBetweenTwoDates1(dateEmissionMin,dateEmissionMax,pageable);
			List<FactureDTO> factureDTOS = getFactureDTOS(results);

			return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());

		}*/
		boolean b = isDate(dateEmissionMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateEmissionMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		if (dateEmissionMax != null && dateEmissionMin != null){

			Date dateMin = (dateEmissionMin != null) ? sdf.parse(dateEmissionMin) : sdf.parse(minDate);
			Date dateMax = (dateEmissionMax != null) ? sdf.parse(dateEmissionMax) : sdf.parse(maxDate);
			if(dateMin.after(dateMax)){
				return null;
			}
		}
		//if (b == true && b1 == true) {
		Page<Object[]> results = factureRepository.filterBetweenTwoDates1(dateEmissionMin, dateEmissionMax, pageable);
		List<FactureDTO> factureDTOS = getFactureDTOS(results);

		return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		//}
		/*else {

			if (dateEmissionMin == null) {
				Page<Object[]> results = factureRepository.findFactureByDateEmissions(dateEmissionMax, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);


				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			}
			if (dateEmissionMax == null) {
				Page<Object[]> results = factureRepository.findFactureByDateEmissions(dateEmissionMin, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);


				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			}


		}
		return null;*/


	}



	@Override
	public List<FactureDTO> searchBetweenDateEcheance(String dateEcheanceMin, String dateEcheanceMax) throws ParseException {

		boolean b = isDate(dateEcheanceMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateEcheanceMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

		if (dateEcheanceMax != null && dateEcheanceMin != null){

			Date dateMin = (dateEcheanceMin != null) ? sdf.parse(dateEcheanceMin) : sdf.parse(minDate);
			Date dateMax = (dateEcheanceMax != null) ? sdf.parse(dateEcheanceMax) : sdf.parse(maxDate);
			if(dateMin.after(dateMax)){
				return null;
			}
		}
			List<Object[]> results = factureRepository.filterBetweenTwoDates(dateEcheanceMin,dateEcheanceMax);
			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);
			return factureDTOS;
			//return factureDTOS;
	}

	@Override
	public List<FactureDTO> searchBetweenDateEmission(String dateEmissionMin, String dateEmissionMax) throws ParseException {

		boolean b = isDate(dateEmissionMin, "yyyy-MM-dd");
		boolean b1 = isDate(dateEmissionMax, "yyyy-MM-dd");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false); // Définir à false pour une validation stricte des dates

	if (dateEmissionMax != null && dateEmissionMin != null){

		Date dateMin = (dateEmissionMin != null) ? sdf.parse(dateEmissionMin) : sdf.parse(minDate);
		Date dateMax = (dateEmissionMax != null) ? sdf.parse(dateEmissionMax) : sdf.parse(maxDate);
		if(dateMin.after(dateMax)){
			return null;
		}
	}
	//	if (b == true && b1 == true) {
			List<Object[]> results = factureRepository.filterBetweenTwoDates1(dateEmissionMin,dateEmissionMax);
			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);
			return factureDTOS;
			//return factureDTOS;
	//	}
		/*else  {
			// Si l'une des dates est nulle, ajustez la requête en conséquence
			if (dateEmissionMin == null) {
				List<Object[]> results = factureRepository.findFactureByDateEmission(dateEmissionMax);
				List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

				//return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
				return factureDTOS;
			}
			if (dateEmissionMax == null) {
				List<Object[]> results = factureRepository.findFactureByDateEmission(dateEmissionMin);
				List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

				//return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
				return factureDTOS;
			}
		}

return null;*/
	}


	/*@Override
	public Page<FactureDTO> advancedSearchWithCriteres1(String nom, String prenom, BigDecimal reliquat, String numero, String dateEmission, String dateNaissance, String dateEcheance, Pageable pageable) {
		List<FactureDTO> result1 = (nom != null) ? searchByNom(nom) : null;
		List<FactureDTO> result2 = (prenom != null) ? searchByPrenom(prenom) : null;
		List<FactureDTO> result3 = (reliquat != null) ? searchByReliquat(reliquat) : null;
		List<FactureDTO> result4 = (numero != null) ? searchByNumeroFacture(numero) : null;
		List<FactureDTO> result5 = (dateEmission != null) ? searchByDateEmission(dateEmission) : null;
		List<FactureDTO> result6 = (dateNaissance != null) ? searchByDateNaissance(dateNaissance) : null;
		List<FactureDTO> result7 = (dateEcheance != null) ? searchByDateEcheance(dateEcheance) : null;

// intersection des resultats
		List<FactureDTO> finalResult = intersectionListImpl(result1, result2, result3, result4, result5, result6,
				result7);

		if (finalResult == null) {
			return null;
		} else

			return new PageImpl<>(finalResult, pageable, finalResult.size());
	}*/

	@Override
	public List<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat) {
		if (minReliquat != null && maxReliquat != null) {
			List<Object[]> results = factureRepository.findAllFactureBetweenReliquats(minReliquat, maxReliquat);
			List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

			return factureDTOS;
		}
		else{
			if (minReliquat == null){
				List<Object[]> results = factureRepository.findAllFactureWithRelMax(maxReliquat);
				List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

				return factureDTOS;
			}
			if (maxReliquat == null){
				List<Object[]> results = factureRepository.findAllFactureWithRelMin(minReliquat);
				List<FactureDTO> factureDTOS = getFactureDTOSByList(results);

				return factureDTOS;
			}
		}
		return null;
	}

	@Override
	public Page<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable) {

		if (minReliquat != null && maxReliquat != null) {
			Page<Object[]> results = factureRepository.filterBetweenReliquat(minReliquat, maxReliquat, pageable);
			List<FactureDTO> factureDTOS = getFactureDTOS(results);

			return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
		}
		else{
			if (minReliquat == null){
				Page<Object[]> results = factureRepository.searchByReliquat(maxReliquat, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);

				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
			}
			if (maxReliquat == null){
				Page<Object[]> results = factureRepository.searchByReliquat(minReliquat, pageable);
				List<FactureDTO> factureDTOS = getFactureDTOS(results);

				return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());

			}
		}
		return null;

	}

	@Override
	public Page<FactureDTO> advancedFilter(List<String> statutPaiement, List<String> statutFacture, String dateEmissionMin, String dateEmissionMax, String dateEcheanceMin, String dateEcheanceMax, BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException {
		List<FactureDTO> result1 = (minReliquat != null || maxReliquat != null)
				? filterBetweenReliquats(minReliquat, maxReliquat)
				: null;
		List<FactureDTO> result5 = (statutPaiement != null) ? findByStatutsPaiements(statutPaiement) : null;
		List<FactureDTO> result6 = (dateEmissionMin != null || dateEmissionMax != null) ? searchBetweenDateEmission(dateEmissionMin,dateEmissionMax) : null;
		List<FactureDTO> result7 = (dateEcheanceMin != null || dateEcheanceMax != null) ? searchBetweenDateEcheance(dateEcheanceMin,dateEcheanceMax) : null;
		List<FactureDTO> result8 = (statutFacture != null) ? findByStatutsFacture(statutFacture) : null;

		// intersection des resultats
		List<FactureDTO> finalResult = intersectionListImpl(result1, result5, result6, result7,result8);
		Page<FactureDTO> test = convertListToPage(finalResult,pageable);

		return new PageImpl<>(test.getContent(), pageable, test.getTotalElements());
	}
	/*public Page<FactureDTO> advancedFilter(List<String> statutPaiement, List<String> statutFacture, String dateEmissionMin, String dateEmissionMax, String dateEcheanceMin, String dateEcheanceMax, BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException {
		// Paginer chaque liste de résultats avant l'intersection
		Page<FactureDTO> pageResult1 = (minReliquat != null || maxReliquat != null)
				? filterBetweenReliquats(minReliquat, maxReliquat, pageable)
				: null;
		Page<FactureDTO> pageResult5 = (statutPaiement != null) ? findByStatutsPaiements(statutPaiement, pageable) : null;
		Page<FactureDTO> pageResult6 = (dateEmissionMin != null || dateEmissionMax != null) ? searchBetweenDateEmission(dateEmissionMin, dateEmissionMax, pageable) : null;
		Page<FactureDTO> pageResult7 = (dateEcheanceMin != null || dateEcheanceMax != null) ? searchBetweenDateEcheance(dateEcheanceMin, dateEcheanceMax, pageable) : null;
		Page<FactureDTO> pageResult8 = (statutFacture != null) ? findByStatutsFacture(statutFacture, pageable) : null;

		// Intersection des résultats paginés
		*//*List<FactureDTO> finalResult = intersectionListImpl(
				pageResult1 != null ? pageResult1.getContent() : null,
				pageResult5 != null ? pageResult5.getContent() : null,
				pageResult6 != null ? pageResult6.getContent() : null,
				pageResult7 != null ? pageResult7.getContent() : null,
				pageResult8 != null ? pageResult8.getContent() : null
		);*//*

		Page<FactureDTO> finalResult = intersectPages(pageResult1,pageResult5,pageResult6,pageResult7,pageResult8);
		//List<FactureDTO> factureDTOS = getFactureDTOSByList(finalResult.getContent());
		Long taille = finalResult.stream().count();
		// Pas besoin de paginer le résultat final ici, la pagination est déjà gérée par la méthode de recherche dans le backend.

		// Créer une nouvelle pagination basée sur les éléments finaux
		return new PageImpl<>(finalResult.getContent(), pageable, finalResult.getTotalElements());
	}*/

	public static <T> Page<T> convertListToPage(List<T> list, Pageable pageable) {
		int startIdx = (int) pageable.getOffset();
		int endIdx = Math.min(startIdx + pageable.getPageSize(), list.size());

		List<T> sublist = list.subList(startIdx, endIdx);

		return new PageImpl<>(sublist, pageable, list.size());}

	@SafeVarargs
	public static <T> Page<T> intersectPages(Page<T>... pages) {
		// Liste pour stocker les pages non nulles
		List<Page<T>> validPages = new ArrayList<>();

		// Filtrer les pages non nulles
		for (Page<T> page : pages) {
			if (page != null && page.getContent() != null) {
				validPages.add(page);
			}
		}

		// Si aucune page valide n'est trouvée, retourner une page vide
		if (validPages.isEmpty()) {
			return new PageImpl<>(new ArrayList<>());
		}

		// Utiliser un ensemble (Set) pour stocker l'intersection des éléments
		Set<T> intersection = new HashSet<>(validPages.get(0).getContent());

		// Parcourir les autres pages et conserver uniquement les éléments communs
		for (int i = 1; i < validPages.size(); i++) {
			intersection.retainAll(new HashSet<>(validPages.get(i).getContent()));
		}

		// Créer une nouvelle page avec l'intersection des éléments
		return new PageImpl<>(new ArrayList<>(intersection), PageRequest.of(0, intersection.size()), intersection.size());
	}
	/*public Page<FactureDTO> advancedFilter(List<String> statutPaiement, List<String> statutFacture, String dateEmissionMin, String dateEmissionMax, String dateEcheanceMin, String dateEcheanceMax, BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException {
		List<FactureDTO> result1 = (minReliquat != null || maxReliquat != null)
				? filterBetweenReliquats(minReliquat, maxReliquat)
				: null;
		List<FactureDTO> result5 = (statutPaiement != null) ? findByStatutsPaiements(statutPaiement) : null;
		List<FactureDTO> result6 = (dateEmissionMin != null || dateEmissionMax != null) ? searchBetweenDateEmission(dateEmissionMin,dateEmissionMax) : null;
		List<FactureDTO> result7 = (dateEcheanceMin != null || dateEcheanceMax != null) ? searchBetweenDateEcheance(dateEcheanceMin,dateEcheanceMax) : null;
		List<FactureDTO> result8 = (statutFacture != null) ? findByStatutsFacture(statutFacture) : null;

		// intersection des resultats
		List<FactureDTO> finalResult = intersectionListImpl(result1, result5, result6, result7,result8);


			return new PageImpl<>(finalResult, pageable, finalResult.size());
	}*/

	/*List<FactureDTO> finalResult = new ArrayList<>();
		long totalElements =0;
		if (minReliquat != null || maxReliquat != null) {
			Page<FactureDTO> result1 = filterBetweenReliquats(minReliquat, maxReliquat, pageable);
			finalResult.addAll(result1.getContent());
			totalElements += result1.getTotalElements();
		}
		if (statutPaiement != null) {
			Page<FactureDTO> result5 = findByStatutsPaiements(statutPaiement, pageable);
			finalResult.addAll(result5.getContent());
			totalElements += result5.getTotalElements();
		}
		if (dateEmissionMin != null || dateEmissionMax != null) {
			Page<FactureDTO> result6 = searchBetweenDateEmission(dateEmissionMin, dateEmissionMax, pageable);
			finalResult.addAll(result6.getContent());
			totalElements += result6.getTotalElements();
		}
		if (dateEcheanceMin != null || dateEcheanceMax != null) {
			Page<FactureDTO> result7 = searchBetweenDateEcheance(dateEcheanceMin, dateEcheanceMax, pageable);
			finalResult.addAll(result7.getContent());
			totalElements += result7.getTotalElements();
		}
		if (statutFacture != null) {
			Page<FactureDTO> result8 = findByStatutsFacture(statutFacture, pageable);
			finalResult.addAll(result8.getContent());
			totalElements += result8.getTotalElements();
		}
		int numberOfElements = finalResult.size();

		// Return PageImpl with the totalElements and numberOfElements calculated
		return new PageImpl<>(finalResult, pageable, totalElements);*/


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
	public Page<FactureDTO> advancedSearchWithCriteres(String nom, String prenom, String matricule, String numero, StatutPaiement statutPaiement, String dateNaissance, StatutFacture statutFacture,Pageable pageable) { //,Pageable pageable
		return null; }


	/**
	 * méthode qui calcule le nombre de facture total dans la BDD
	 * contrat service
	 * */
	@Override
	public Long countFact() {
		return factureRepository.countFacture();
	}

	@Override
	public Long countFactPerStatutPayment(String statutPaiement) {
		return factureRepository.countFactureByStatutPayment(statutPaiement);
	}

	@Override
	public Long contFactureRemise() {
		return factureRepository.countFactureRemise();
	}

	@Override
	public Long getTotalReliquat() {
		return factureRepository.countFactureReliquat();
	}

	@Override
	public Long countFactByDateSupression() {
		return factureRepository.countFactureByDateSuppression();
	}
	/**
	 * méthode qui calcule le nombre de facture par statutpaiement dans la BDD
	 * contrat service
	 * */

	// End user code

}
