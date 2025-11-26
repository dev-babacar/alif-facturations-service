package net.atos.alif.repository;

import net.atos.alif.entities.FactureEntity;
import net.atos.alif.enums.StatutFacture;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import net.atos.alif.enums.StatutPaiement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

import java.util.List;

@Repository
public interface FactureRepository extends JpaRepository<FactureEntity, Long>, JpaSpecificationExecutor<FactureEntity> {

    // Start user code
    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC",
            nativeQuery = true)
    Page<Object[]> findAllMontantTotalPercuOperationFactureNative(Pageable pageable);

    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE  F.\"ID_APPRENANT\" IN" +
                    "(SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"NOM\" ILIKE :nom%)" +
                    " GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ",
            nativeQuery = true)
    List<Object[]> findFactureByName(String nom);

    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE  F.\"ID_APPRENANT\" IN" +
                    "(SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"PRENOM\" ILIKE :prenom%)" +
                    " GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ",
            nativeQuery = true)
    List<Object[]> findFactureByFirstName(String prenom);

    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE  F.\"ID_APPRENANT\" IN" +
                    "(SELECT P.\"ID\" FROM public.\"Personne\" P WHERE CAST(P.\"DATE_NAISSANCE\" AS TEXT) ILIKE :dateNaissance%)" +
                    " GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ",
            nativeQuery = true)
    List<Object[]> findFactureByBirthday(String dateNaissance);

    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE  F.\"ID_APPRENANT\" IN (SELECT  A.\"ID_PERSONNE\" FROM public.\"Apprenant\" A WHERE A.\"MATRICULE\" ILIKE :matricule%)" +
                    " GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ",
            nativeQuery = true)
    List<Object[]> findFactureByMatricule(String matricule);

    List<FactureEntity> findFacturesByApprenantId(long apprenantId);
    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_PAIEMENT\" ILIKE :statutPaiement% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC",
            nativeQuery = true)
    Page<Object[]> findByStatutPaiement(StatutPaiement statutPaiement,Pageable pageable);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_PAIEMENT\" IN (:statutsPaiement) GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> findByStatutsPaiement(@Param("statutsPaiement") List<String> statutsPaiement, Pageable pageable);
//debut changement list en page
    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_PAIEMENT\" IN (:statutsPaiement) GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> findByStatutsPaiements(@Param("statutsPaiement") List<String> statutsPaiement);
//fin du modif
@Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_FACTURE\" IN (:statutsFacture) GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
List<Object[]> findByStatutsFacture(@Param("statutsFacture") List<String> statutsFacture);
    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_FACTURE\" IN (:statutsFacture) GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> findByStatutsFacture(@Param("statutsFacture") List<String> statutsFacture, Pageable pageable);
    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_FACTURE\" ILIKE :statutFacture% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC",
            nativeQuery = true)
    List<Object[]> findByStatutFacture(StatutFacture statutFacture);

    /*@Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE " +
                    "(NULL IS NULL OR F.\"STATUT_FACTURE\" IN (:statutsFacture)) " +
                    "AND (NULL IS NULL OR F.\"STATUT_PAIEMENT\" IN (:statutsPaiement)) " +
                    "AND (NULL IS NULL OR F.\"STATUT_PAIEMENT\" LIKE CONCAT('%', :statutPaiement, '%')) " +
                    "AND (NULL IS NULL OR F.\"DATE_ECHEANCE\"  >= CAST(:dateEcheanceMin AS DATE) AND F.\"DATE_ECHEANCE\" <= CAST(:dateEcheanceMax AS DATE) )) " +
                    "AND (NULL IS NULL OR F.\"DATE_EMISSION\"  >= CAST(:dateEmissionMin AS DATE) AND F.\"DATE_EMISSION\" <= CAST(:dateEmssionMax AS DATE))) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"PRENOM\" LIKE CONCAT('%', :prenom, '%'))) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT P.\"ID\" FROM public.\"Personne\" P WHERE CAST(P.\"DATE_NAISSANCE\" AS TEXT) LIKE CONCAT('%', :dateNaissance, '%'))) " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    Page<Object[]> advancedFilter(@Param("statutsFacture") List<String> statutsFacture,
                                  @Param("statutsPaiement") List<String> statutsPaiement,
                                  String dateEcheanceMin,
                                  String dateEcheanceMax,
                                  String dateEmissionMin,
                                  String dateEmssionMax,
                                  BigDecimal minReliquat,
                                  BigDecimal maxReliquat,
                                  Pageable pageable);*/
    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"NUMERO\" ILIKE :numero% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC",
            nativeQuery = true)
    List<Object[]> findByNumeroIgnoreCase(String numero);


    /**
     * on recherche par critére ; on recherche d'abord par le numéro de facture qui se trouve dans l'entité facture, s'il n'est pas trouvé, on fait une jointure par l'opérateur IN avec Apprenant;
     * dans apprenant on cherche les id personne en testant avec le matricule qui lui se trouve dans apprenant s'il n'est pas trouvé on joint la facture avec Personne avec l'operateur IN en cherchant
     * l'id  de Personne avec des tests sur le nom ou le prénom, ou la date de naissance
     */
    @Query(
            value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE F.\"NUMERO\" ILIKE CONCAT('%', :keyWord, '%') OR F.\"ID_APPRENANT\" IN (SELECT  A.\"ID_PERSONNE\" FROM public.\"Apprenant\" A WHERE A.\"MATRICULE\" ILIKE :keyWord%) OR F.\"ID_APPRENANT\" IN" +
                    "(SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"NOM\" ILIKE CONCAT('%', :keyWord, '%')  OR P.\"PRENOM\" ILIKE CONCAT('%', :keyWord, '%') OR CAST(P.\"DATE_NAISSANCE\" AS TEXT) ILIKE :keyWord%)" +
                    " GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC ",
            nativeQuery = true)
    Page<Object[]> rechercheStandard(@Param("keyWord") String keyWord,Pageable pageable);

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE " +
                    "(NULL IS NULL OR F.\"NUMERO\" LIKE CONCAT('%', :numero, '%')) " +
                    "AND (NULL IS NULL OR F.\"STATUT_FACTURE\" LIKE CONCAT('%', :statutFacture, '%')) " +
                    "AND (NULL IS NULL OR F.\"STATUT_PAIEMENT\" LIKE CONCAT('%', :statutPaiement, '%')) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT A.\"ID_PERSONNE\" FROM public.\"Apprenant\" A WHERE A.\"MATRICULE\" LIKE CONCAT('%', :matricule, '%'))) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"NOM\" LIKE CONCAT('%', :nom, '%'))) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT P.\"ID\" FROM public.\"Personne\" P WHERE P.\"PRENOM\" LIKE CONCAT('%', :prenom, '%'))) " +
                    "AND (NULL IS NULL OR F.\"ID_APPRENANT\" IN (SELECT P.\"ID\" FROM public.\"Personne\" P WHERE CAST(P.\"DATE_NAISSANCE\" AS TEXT) LIKE CONCAT('%', :dateNaissance, '%'))) " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    Page<Object[]> advancedSearch(@Param("nom") String nom,
                                  @Param("prenom") String prenom,
                                  @Param("matricule") String matricule,
                                  @Param("numero") String numero,
                                  @Param("statutPaiement") StatutPaiement statutPaiement,
                                  @Param("dateNaissance") String dateNaissance,
                                  @Param("statutFacture") StatutFacture statutFacture,
                                  Pageable pageable);


    @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE " +
            "(:dateEcheanceMin IS NULL OR F.\"DATE_EMISSION\" >= CAST(:dateEcheanceMin AS DATE)) AND " +
            "(:dateEcheanceMax IS NULL OR F.\"DATE_EMISSION\" <= CAST(:dateEcheanceMax AS DATE)) " +
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> filterBetweenTwoDates(String dateEcheanceMin,
                                         String dateEcheanceMax,Pageable pageable);

    @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE " +
            "(:dateEmissionMin IS NULL OR F.\"DATE_EMISSION\" >= CAST(:dateEmissionMin AS DATE)) AND " +
            "(:dateEmssionMax IS NULL OR F.\"DATE_EMISSION\" <= CAST(:dateEmssionMax AS DATE)) " +
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> filterBetweenTwoDates1(@Param("dateEmissionMin") String dateEmissionMin,
                                          @Param("dateEmssionMax") String dateEmssionMax,Pageable pageable);



    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) >= :minReliquat " +
                    "AND COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) < :maxReliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    Page<Object[]> filterBetweenReliquat(BigDecimal minReliquat,
                                         BigDecimal maxReliquat,Pageable pageable);

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE " +
                    " CAST(F.\"DATE_EMISSION\" AS TEXT) LIKE CONCAT('%', :dateEmission, '%')" +
                    "AND CAST(F.\"DATE_ECHEANCE\" AS TEXT) LIKE CONCAT('%', :dateEcheance, '%')"+
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    Page<Object[]> filterBetweenTwoFactures(String dateEmission,
                                            String dateEcheance,Pageable pageable);

/*    @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE HAVING COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) LIKE  CONCAT('%', :reliquat, '%') " +
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)*/

    /*@Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL " +
            "AND (:reliquat IS NULL OR COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) = :reliquat) " +
            "GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" " +
            "ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> searchByReliquat(BigDecimal reliquat);*/

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) = :reliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    List<Object[]> searchByReliquat(BigDecimal reliquat);

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) = :reliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    Page<Object[]> searchByReliquat(BigDecimal reliquat,Pageable pageable);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_PAIEMENT\" ILIKE :statutPaiement% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> findByStatutPayment(StatutPaiement statutPaiement);
    @Query(value = "SELECT COUNT(*) FROM public.\"Facture\" F WHERE CAST(F.\"STATUT_PAIEMENT\" AS TEXT) ILIKE :statutPaiement% ", nativeQuery = true)
    Long countFactureByStatutPayment(String statutPaiement);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" "
            +
            "WHERE CAST(F.\"DATE_EMISSION\" AS TEXT) " +
            " ILIKE :dateEmission% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> findFactureByDateEmission(String dateEmission);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" "
            +
            "WHERE CAST(F.\"DATE_ECHEANCE\" AS TEXT) " +
            " ILIKE :dateEcheance% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> findFactureByDateEcheance(String dateEcheance);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" "
            +
            "WHERE CAST(F.\"DATE_EMISSION\" AS TEXT) " +
            " ILIKE :dateEmission% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> findFactureByDateEmissions(String dateEmission,Pageable pageable);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" "
            +
            "WHERE CAST(F.\"DATE_ECHEANCE\" AS TEXT) " +
            " ILIKE :dateEcheance% GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    Page<Object[]> findFactureByDateEcheances(String dateEcheance,Pageable pageable);

    /**
     * méthode qui calcule le nombre de facture total dans la BDD
     * requete native
     * */
    @Query(value = "SELECT COUNT(*) FROM public.\"Facture\" F ", nativeQuery = true)
    Long countFacture();
    @Query(value = "SELECT COUNT(*) FROM public.\"Facture\" F  WHERE  CAST(F.\"STATUT_PAIEMENT\" AS TEXT) LIKE :statutPaiement%", nativeQuery = true)
    Long countFacturePerStatutPayment(StatutPaiement statutPaiement);

    /**
     * méthode qui calcule le nombre de facture par statutPaiement dans la BDD
     * requete native
     * */

    // @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE(OPF.\"RELIQUAT\",0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\",OPF.\"RELIQUAT\" HAVING COALESCE(OPF.\"RELIQUAT\",0) BETWEEN :minReliquat AND :maxReliquat ORDER BY F.\"ID\", F.\"NUMERO\", OPF.\"RELIQUAT\" DESC", nativeQuery = true)
    /*@Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "WHERE reliquat >= :minReliquat AND reliquat < :maxReliquat " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
            @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"STATUT_FACTURE\" IN (:statutsFacture) GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)

    )*/
//   @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" HAVING COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) BETWEEN :minReliquat AND :maxReliquat ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) >= :minReliquat " +
                    "AND COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) <= :maxReliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    List<Object[]> findAllFactureBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat);

    /*@Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL " +
            "GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\" " +
            "AND (:minReliquat IS NULL OR COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) = :minReliquat) " +
            "AND (:maxReliquat IS NULL OR COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) = :maxReliquat) " +
            "HAVING COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) BETWEEN COALESCE(:minReliquat, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0)) AND COALESCE(:maxReliquat, COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0)) " +
            "ORDER BY F.\"ID\", F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> findAllFactureBetweenReliquats(BigDecimal minReliquat, BigDecimal maxReliquat);*/

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) >= :minReliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    List<Object[]> findAllFactureWithRelMin(BigDecimal minReliquat);

    @Query(
            value = "SELECT " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\", " +
                    "F.\"DATE_EMISSION\", " +
                    "F.\"STATUT_FACTURE\", " +
                    "F.\"STATUT_PAIEMENT\", " +
                    "F.\"MODE_GENERATION\", " +
                    "F.\"NATURE_FACTURE\", " +
                    "F.\"DATE_SUPPRESSION\", " +
                    "F.\"ID_DEVISE\", " +
                    "F.\"ID_APPRENANT\", " +
                    "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
                    "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
                    "EF.\"ID\" AS elementId " +
                    "FROM " +
                    "public.\"Facture\" F " +
                    "LEFT JOIN " +
                    "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
                    "LEFT JOIN " +
                    "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
                    "GROUP BY " +
                    "F.\"ID\", " +
                    "EF.\"ID\", " +
                    "F.\"NUMERO\", " +
                    "F.\"MONTANT\", " +
                    "F.\"REMISE\", " +
                    "F.\"DATE_ECHEANCE\" " +
                    "HAVING " +
                    "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) <= :maxReliquat " +
                    "ORDER BY " +
                    "F.\"ID\", " +
                    "F.\"NUMERO\" ASC",
            nativeQuery = true
    )
    List<Object[]> findAllFactureWithRelMax(BigDecimal maxReliquat);


    @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE " +
            "(:dateEmissionMin IS NULL OR F.\"DATE_EMISSION\" >= CAST(:dateEmissionMin AS DATE)) AND " +
            "(:dateEmssionMax IS NULL OR F.\"DATE_EMISSION\" <= CAST(:dateEmssionMax AS DATE)) " +
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> filterBetweenTwoDates1(String dateEmissionMin,
                                          String dateEmssionMax);
   /* @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE " +
            "F.\"DATE_EMISSION\" >= CAST(:dateEmissionMin AS DATE) " +
            "AND F.\"DATE_ECHEANCE\" <= CAST(:dateEmssionMax AS DATE)" +
            "AND (F.\"DATE_EMISSION\" <> F.\"DATE_ECHEANCE\" OR :dateEmissionMin <> :dateEmssionMax) " + // Ajout de la condition pour gérer les dates identiques
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> filterBetweenTwoDates1(String dateEmissionMin,
                                          String dateEmssionMax);*/


    @Query(value = "SELECT " +
            "F.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\", " +
            "F.\"DATE_EMISSION\", " +
            "F.\"STATUT_FACTURE\", " +
            "F.\"STATUT_PAIEMENT\", " +
            "F.\"MODE_GENERATION\", " +
            "F.\"NATURE_FACTURE\", " +
            "F.\"DATE_SUPPRESSION\", " +
            "F.\"ID_DEVISE\", " +
            "F.\"ID_APPRENANT\", " +
            "(F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, " +
            "COALESCE(SUM(OPF.\"MONTANT_PERCU\"),0) AS montantTotalPercu, " +
            "COALESCE((F.\"MONTANT\" - F.\"REMISE\" - SUM(OPF.\"MONTANT_PERCU\")),0) AS reliquat, " +
            "EF.\"ID\" AS elementId " +
            "FROM " +
            "public.\"Facture\" F " +
            "LEFT JOIN " +
            "public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "LEFT JOIN " +
            "public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "WHERE " +
            "(:dateEcheanceMin IS NULL OR F.\"DATE_ECHEANCE\" >= CAST(:dateEcheanceMin AS DATE)) AND " +
            "(:dateEcheanceMax IS NULL OR F.\"DATE_ECHEANCE\" <= CAST(:dateEcheanceMax AS DATE)) " +
            "GROUP BY " +
            "F.\"ID\", " +
            "EF.\"ID\", " +
            "F.\"NUMERO\", " +
            "F.\"MONTANT\", " +
            "F.\"REMISE\", " +
            "F.\"DATE_ECHEANCE\" " +
            "ORDER BY " +
            "F.\"ID\", " +
            "F.\"NUMERO\" ASC", nativeQuery = true)
    List<Object[]> filterBetweenTwoDates(String dateEcheanceMin,
                                         String dateEcheanceMax);

    @Query(value = "SELECT F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\", F.\"DATE_EMISSION\", F.\"STATUT_FACTURE\", F.\"STATUT_PAIEMENT\", F.\"MODE_GENERATION\", F.\"NATURE_FACTURE\", F.\"DATE_SUPPRESSION\", F.\"ID_DEVISE\", F.\"ID_APPRENANT\", (F.\"MONTANT\" - F.\"REMISE\") AS MONTANT_A_PAYER, COALESCE((SUM(OPF.\"MONTANT_PERCU\")),0) AS montantTotalPercu, COALESCE(OPF.\"RELIQUAT\",0) AS reliquat,EF.\"ID\" AS elementId FROM public.\"Facture\" F LEFT JOIN public.\"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\" LEFT JOIN public.\"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" WHERE F.\"DATE_SUPPRESSION\" IS NULL GROUP BY F.\"ID\", EF.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\",OPF.\"RELIQUAT\" HAVING COALESCE(OPF.\"RELIQUAT\",0) BETWEEN :minReliquat AND :maxReliquat ORDER BY F.\"ID\", F.\"NUMERO\", OPF.\"RELIQUAT\" DESC", nativeQuery = true)
    Page<Object[]> findAllFactureBetweenReliquat(BigDecimal minReliquat, BigDecimal maxReliquat,Pageable pageable);



    @Query(value = "SELECT OF.\"DATE_OPERATION\"," +

            " OF.\"MODE_PAIEMENT\"," +
            " OF.\"REFERENCE\"," +
            " OF.\"FRAIS_ANNULATION\"," +
            " OF.\"MONTANT_A_PERCEVOIR\"," +
            " OF.\"MONTANT_PERCU\"," +
            " OF.\"RELIQUAT\" " +
            " EF.\"NATURE_ELEMENT\"," +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    Page<Object[]> findAllOperations(Pageable pageable);


    @Query(value = "SELECT COUNT(*) FROM("+
            "SELECT F.\"ID\""+
            "FROM public.\"Facture\" F " +
            "LEFT JOIN \"ElementFacture\" EF ON EF.\"ID_FACTURE\" = F.\"ID\""+
            "LEFT JOIN \"OperationFacture\" OPF ON OPF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\""+
            "GROUP BY F.\"ID\", F.\"NUMERO\", F.\"MONTANT\", F.\"REMISE\", F.\"DATE_ECHEANCE\""+
            "HAVING COALESCE((F.\"MONTANT\" - F.\"REMISE\")- SUM(OPF.\"MONTANT_PERCU\"),0) > 0.00" + ") AS temp", nativeQuery = true)
    Long countFactureReliquat();

    @Query(value = "SELECT COUNT(*) FROM public.\"Facture\" F  WHERE F.\"REMISE\" > 0.00", nativeQuery = true)
    Long countFactureRemise();

    @Query(value = "SELECT COUNT(*) FROM public.\"Facture\" F WHERE F.\"DATE_SUPPRESSION\" IS NULL", nativeQuery = true)
    Long countFactureByDateSuppression();
}
