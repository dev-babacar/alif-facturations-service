package net.atos.alif.services;

import net.atos.alif.dto.FactureDTO;

import net.atos.alif.dto.OperationFactureDTO;
import net.atos.alif.enums.StatutFacture;
import net.atos.alif.enums.StatutPaiement;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

import java.text.ParseException;
import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link FactureDTO} objects.
 */
public interface FactureService {


    /**
     * Save a {@link FactureDTO} object
     *
     * @param factureDTO The DTO object
     * @return The stored {@link FactureDTO} object
     */
    FactureDTO createFacture(FactureDTO factureDTO) throws Exception;

    /**
     * Find By id a {@link FactureDTO} object by its id
     *
     * @param id The id of the {@link FactureDTO} object
     * @return The found {@link FactureDTO} object
     */
    FactureDTO findFactureById(Long id);


    /**
     * Find all {@link FactureDTO} objects
     *
     * @return The list of {@link FactureDTO} objects
     */
    List<FactureDTO> findAllFactures();

    /**
     * Update a {@link FactureDTO} object
     *
     * @param factureDTO The {@link FactureDTO} object
     * @return The updated {@link FactureDTO} object
     */
    FactureDTO updateFacture(FactureDTO factureDTO) throws Exception;

    /**
     * Delete a {@link FactureDTO} object
     *
     * @param id The id of the {@link FactureDTO} object
     */
    void deleteFacture(Long id);

    /**
     * Check if a {@link FactureDTO} object exists
     *
     * @param id The id of the {@link FactureDTO} object
     * @return True if the {@link FactureDTO} object exists, false otherwise
     */
    boolean existsById(Long id);

    /**
     * Check fields rules of a {@link FactureDTO} object :
     * - All the mandatory fields should be set
     * - All the unique valuesControls before create/update of a {@link FactureDTO}
     * object
     *
     * @param factureDTO The DTO object
     */
    void checkFields(FactureDTO factureDTO) throws Exception;

    // Start user code
    /**
     * Find all {@link FactureDTO} objects
     *
     * @return The list of {@link FactureDTO} objects
     */


    Page<FactureDTO> filterByDate( String dateEmission, String dateEcheance,Pageable pageable);
    Page<FactureDTO> advancedSearch1(String critere,Pageable pageable); // ON privilégie cette api pour la recherche standard
    Page<FactureDTO> advancedSearchWithCriteres(String nom, String prenom,String matricule, String numero, StatutPaiement statutPaiement, String dateNaissance, StatutFacture statutFacture,Pageable pageable); //,Pageable pageable
    List<FactureDTO> searchByDateNaissance(String dateNaissance);
    //List<FactureDTO> searchByNomPrenom(String nom, String prenom);
    List<FactureDTO> searchByDateEcheance(String dateEcheance);
    List<FactureDTO> searchByDateEmission(String dateEmission);
    Page<FactureDTO> filterBetweenReliquat(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);

   // List<FactureDTO> searchByReliquat(BigDecimal reliquat);
   /* Page<FactureDTO> advancedSearchWithCriteres1(String nom, String prenom, BigDecimal reliquat, String numero,
                                                 String dateEmission, String dateNaissance, String dateEcheance, Pageable pageable);*/
    List<FactureDTO> searchByNom(String nom);

    List<FactureDTO> searchByPrenom(String prenom);

    /**
     * Find all {@link FactureDTO} objects
     *
     * @return The list of {@link FactureDTO} objects
     */
    Page<FactureDTO> findAllMontantTotalPercuOperationFacture(Pageable pageable);


    List<FactureDTO> searchByNumeroFacture(String numero);

    List<FactureDTO> searchBycriteria(String matricule);

    List<FactureDTO> searchByStatutPayment(StatutPaiement statutPaiement);

    Page<FactureDTO> searchByStatutPaiement(StatutPaiement statutPaiement,Pageable pageable);

   // Page<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement, Pageable pageable);
    Page<FactureDTO> findByStatutsPaiement(List<String> statutsPaiement, Pageable pageable);

    /*@Override
    public Page<FactureDTO> findByStatutsPaiement(List<String> statutsPaiement, Pageable pageable) {
        Page<Object[]> results = factureRepository.findByStatutsPaiement(statutsPaiement,pageable);
        List<FactureDTO> factureDTOS = getFactureDTOS(results);

        return new PageImpl<>(factureDTOS, pageable, results.getTotalElements());
    }*/
    //debut
    Page<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement, Pageable pageable);
//fin
    List<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement);
    Page<FactureDTO> findByStatutsFacture(List<String> statutsFacture, Pageable pageable);
    List<FactureDTO> findByStatutsFacture(List<String> statutsFacture);

    List<FactureDTO> filterByStatutFacture(StatutFacture statutFacture);
    // List<FactureDTO> filterByStatutPaiement(StatutPaiement statutPaiement);

    List<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat);

    Page<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);

    List<FactureDTO> searchBetweenDateEcheance(String dateEcheanceMin,String dateEcheanceMax) throws ParseException;

    List<FactureDTO> searchBetweenDateEmission(String dateEmissionMin,String dateEmissionMax) throws ParseException;

    Page<FactureDTO> searchBetweenDateEcheance(String dateEcheanceMin,String dateEcheanceMax,Pageable pageable) throws ParseException;

    Page<FactureDTO> searchBetweenDateEmission(String dateEmissionMin,String dateEmissionMax,Pageable pageable) throws ParseException;



   // Page<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);
    Page<FactureDTO> advancedFilter(List<String> statutPaiement,List<String> statutFacture, String dateEmissionMin,
                                    String dateEmissionMax, String dateEcheanceMin,
                                    String dateEcheanceMax,
                                    BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable) throws ParseException;


    /**
     * Archive a {@link FactureDTO} object
     *
     * @param id The id of the {@link FactureDTO} object
     */
    void archiveFacture(Long id);
    /**
     * méthode qui calcule le nombre de facture total dans la BDD
     * contrat service
     * */
    Long countFact();

    Long countFactPerStatutPayment(String statutPaiement);


    Long contFactureRemise();

    Long getTotalReliquat();

    Long countFactByDateSupression();
/**
 * méthode qui calcule le nombre de facture par statutPaiement dans la BDD
 * contrat service
 *
 */
    // End user code

    /**
     * Save a {@link FactureDTO} object
     * 
     * @param factureDTO The DTO object
     * @return The stored {@link FactureDTO} object
     *//*
    FactureDTO createFacture(FactureDTO factureDTO) throws Exception;

    *//**
     * Find By id a {@link FactureDTO} object by its id
     * 
     * @param id The id of the {@link FactureDTO} object
     * @return The found {@link FactureDTO} object
     *//*
    FactureDTO findFactureById(Long id);


    *//**
     * Find all {@link FactureDTO} objects
     * 
     * @return The list of {@link FactureDTO} objects
     *//*
    List<FactureDTO> findAllFactures();

    *//**
     * Update a {@link FactureDTO} object
     * 
     * @param factureDTO The {@link FactureDTO} object
     * @return The updated {@link FactureDTO} object
     *//*
    FactureDTO updateFacture(FactureDTO factureDTO) throws Exception;

    *//**
     * Delete a {@link FactureDTO} object
     * 
     * @param id The id of the {@link FactureDTO} object
     *//*
    void deleteFacture(Long id);

    *//**
     * Check if a {@link FactureDTO} object exists
     * 
     * @param id The id of the {@link FactureDTO} object
     * @return True if the {@link FactureDTO} object exists, false otherwise
     *//*
    boolean existsById(Long id);

    *//**
     * Check fields rules of a {@link FactureDTO} object :
     * - All the mandatory fields should be set
     * - All the unique valuesControls before create/update of a {@link FactureDTO}
     * object
     * 
     * @param factureDTO The DTO object
     *//*
    void checkFields(FactureDTO factureDTO) throws Exception;

    // Start user code
    *//**
     * Find all {@link FactureDTO} objects
     * 
     * @return The list of {@link FactureDTO} objects
     *//*


   Page<FactureDTO> filterByDate( String dateEmission, String dateEcheance,Pageable pageable);
    Page<FactureDTO> advancedSearch1(String critere,Pageable pageable); // ON privilégie cette api pour la recherche standard
    Page<FactureDTO> advancedSearchWithCriteres(String nom, String prenom,String matricule, String numero, StatutPaiement statutPaiement, String dateNaissance, StatutFacture statutFacture,Pageable pageable); //,Pageable pageable
    List<FactureDTO> searchByDateNaissance(String dateNaissance);
    //List<FactureDTO> searchByNomPrenom(String nom, String prenom);

   
    List<FactureDTO> searchByNom(String nom);

    List<FactureDTO> searchByPrenom(String prenom);

    *//**
     * Find all {@link FactureDTO} objects
     * 
     * @return The list of {@link FactureDTO} objects
     *//*
    Page<FactureDTO> findAllMontantTotalPercuOperationFacture(Pageable pageable);

    List<FactureDTO> searchByNumeroFacture(String numero);

    List<FactureDTO> searchBycriteria(String matricule);

    List<FactureDTO> searchByStatutPayment(StatutPaiement statutPaiement);

    Page<FactureDTO> searchByStatutPaiement(StatutPaiement statutPaiement,Pageable pageable);
    List<FactureDTO> searchByDateEmission(String dateEmission);
    List<FactureDTO> searchByDateEcheance(String dateEcheance);

    Page<FactureDTO> filterBetweenReliquat(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);
    List<FactureDTO> searchByReliquat(BigDecimal reliquat);
    Page<FactureDTO> findByStatutsPaiement(List<String> statutsPaiement, Pageable pageable);
    List<FactureDTO> findByStatutsPaiements(List<String> statutsPaiement);
    Page<FactureDTO> findByStatutsFacture(List<String> statutsFacture, Pageable pageable);
    List<FactureDTO> findByStatutsFacture(List<String> statutsFacture);

    List<FactureDTO> filterByStatutFacture(StatutFacture statutFacture);
   // List<FactureDTO> filterByStatutPaiement(StatutPaiement statutPaiement);

    List<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat);

    List<FactureDTO> searchBetweenDateEcheance(String dateEcheanceMin,String dateEcheanceMax);

    List<FactureDTO> searchBetweenDateEmission(String dateEmissionMin,String dateEmissionMax);

    Page<FactureDTO> advancedSearchWithCriteres1(String nom, String prenom, BigDecimal reliquat, String numero,
                                                 String dateEmission, String dateNaissance, String dateEcheance, Pageable pageable);

    Page<FactureDTO> filterBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);
    Page<FactureDTO> advancedFilter(List<String> statutPaiement,List<String> statutFacture, String dateEmissionMin,
                                    String dateEmissionMax, String dateEcheanceMin,
                                    String dateEcheanceMax,
                                    BigDecimal minReliquat, BigDecimal maxReliquat, Pageable pageable);

   
    *//**
     * Archive a {@link FactureDTO} object
     * 
     * @param id The id of the {@link FactureDTO} object
     *//*
    void archiveFacture(Long id);
    *//**
     * méthode qui calcule le nombre de facture total dans la BDD
     * contrat service
     * *//*
    Long countFact();

    Long countFactPerStatutPayment(String statutPaiement);
*//**
 * méthode qui calcule le nombre de facture par statutPaiement dans la BDD
 * contrat service
 *
 *//*
    // End user code*/

}
