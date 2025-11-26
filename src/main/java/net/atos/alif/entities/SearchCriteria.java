package net.atos.alif.entities;

import net.atos.alif.clients.dto.ApprenantDTO;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.*;
import java.util.ArrayList;
import java.util.List;

public class SearchCriteria {

    // Start user code
    public  Specification<FactureEntity> SearchCritere1(String numero, String matricule) {   // , String nom, String prenom,String dateDeNaissance
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (numero != null && !numero.isEmpty()) {
                // Exemple de critère simple sur le champ1 de l'entité Facture
                predicates.add(criteriaBuilder.equal(root.get("numero"), numero));
            }

            if (matricule != null && !matricule.isEmpty()) {
                // Exemple de critère sur un champ de l'entité Apprenant liée
                Join<FactureEntity, ApprenantDTO> enfantJoin = root.join("enfants", JoinType.LEFT);
                predicates.add(criteriaBuilder.equal(enfantJoin.get("matricule"), matricule));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }


    public  Specification<FactureEntity> SearchCritere(String paramValue) {
        return (Root<FactureEntity> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Add conditions for ParentEntity properties
            if (paramValue != null) {
                predicates.add(criteriaBuilder.or(
                        criteriaBuilder.equal(root.get("numero"), paramValue)
                       // criteriaBuilder.equal(root.get("property2"), paramValue)
                ));
            }

            // Join the ChildEntity and add conditions on its properties
            root.fetch("FactureEntity");
            predicates.add(criteriaBuilder.or(
                    criteriaBuilder.equal(root.join("FactureEntity").get("matricule"), paramValue)
                  //  criteriaBuilder.equal(root.join("FactureEntity").get("childProperty2"), paramValue)
            ));

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
    // End user code
}
