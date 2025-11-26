package net.atos.alif.repository;

import net.atos.alif.entities.OperationFactureEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface OperationFactureRepository extends JpaRepository<OperationFactureEntity, Long> {

    @Query(value = "SELECT OF.\"DATE_OPERATION\", OF.\"MODE_PAIEMENT\", OF.\"REFERENCE\", OF.\"NATURE_OPERATION\", OF.\"FRAIS_ANNULATION\", OF.\"MONTANT_A_PERCEVOIR\", OF.\"MONTANT_PERCU\", OF.\"RELIQUAT\", EF.\"NATURE_ELEMENT\" " +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    Page<Object[]> findAllOperations(Pageable pageable);

   @Query(value = "SELECT OF.\"DATE_OPERATION\", OF.\"MODE_PAIEMENT\", OF.\"REFERENCE\", OF.\"NATURE_OPERATION\", OF.\"FRAIS_ANNULATION\", OF.\"MONTANT_A_PERCEVOIR\", OF.\"MONTANT_PERCU\", OF.\"RELIQUAT\", EF.\"NATURE_ELEMENT\" " +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
           "WHERE OF.\"MODE_PAIEMENT\" IN (:modePaiement)"+
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    List<Object[]> findOpByModePayment(@Param("modePaiement") List<String> modePaiement);

    @Query(value = "SELECT OF.\"DATE_OPERATION\", OF.\"MODE_PAIEMENT\", OF.\"REFERENCE\", OF.\"NATURE_OPERATION\", OF.\"FRAIS_ANNULATION\", OF.\"MONTANT_A_PERCEVOIR\", OF.\"MONTANT_PERCU\", OF.\"RELIQUAT\", EF.\"NATURE_ELEMENT\" " +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "WHERE OF.\"NATURE_OPERATION\" IN (:natureOperation)"+
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    List<Object[]> findOpByNatureOp(@Param("natureOperation") List<String> natureOperation);

    @Query(value = "SELECT OF.\"DATE_OPERATION\", OF.\"MODE_PAIEMENT\", OF.\"REFERENCE\", OF.\"NATURE_OPERATION\", OF.\"FRAIS_ANNULATION\", OF.\"MONTANT_A_PERCEVOIR\", OF.\"MONTANT_PERCU\", OF.\"RELIQUAT\", EF.\"NATURE_ELEMENT\" " +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "WHERE " +
            "(:dateOpMin IS NULL OR OF.\"DATE_OPERATION\" >= CAST(:dateOpMin AS DATE)) AND " +
            "(:dateOpMax IS NULL OR OF.\"DATE_OPERATION\" <= CAST(:dateOpMax AS DATE)) " +
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    List<Object[]> findOpBetweenDateOp(String dateOpMin,
                                       String dateOpMax);

    @Query(value = "SELECT OF.\"DATE_OPERATION\", OF.\"MODE_PAIEMENT\", OF.\"REFERENCE\", OF.\"NATURE_OPERATION\", OF.\"FRAIS_ANNULATION\", OF.\"MONTANT_A_PERCEVOIR\", OF.\"MONTANT_PERCU\", OF.\"RELIQUAT\", EF.\"NATURE_ELEMENT\" " +
            "FROM public.\"OperationFacture\" OF " +
            "LEFT JOIN public.\"ElementFacture\" EF ON OF.\"ID_ELEMENT_FACTURE\" = EF.\"ID\" " +
            "LEFT JOIN public.\"Facture\" F ON EF.\"ID_FACTURE\" = F.\"ID\" " +
            "WHERE " +
            "(:minRel IS NULL OR OF.\"RELIQUAT\" >= :dateOpMin ) AND " +
            "(:maxRel IS NULL OR OF.\"RELIQUAT\" <= :dateOpMax) " +
            "ORDER BY OF.\"DATE_OPERATION\" ASC",
            countQuery = "SELECT count(*) FROM public.\"OperationFacture\" OF",
            nativeQuery = true)
    List<Object[]> findOpBetweenReliquat(BigDecimal minRel,
                                         BigDecimal maxRel);
}
