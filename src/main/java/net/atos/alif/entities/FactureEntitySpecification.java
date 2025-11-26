package net.atos.alif.entities;

import net.atos.alif.clients.dto.ApprenantDTO;
import org.springframework.data.jpa.domain.Specification;

import javax.persistence.criteria.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FactureEntitySpecification {


    // Start user code
    // une classe spécification spring data JPA qui permet de filtrer avec deux dates
    public Specification<FactureEntity> filterSpec(String dateEmission, String dateEcheance){
        return (Root<FactureEntity> root, CriteriaQuery<?> query, CriteriaBuilder criteriaBuilder) -> {
            Predicate predicate = criteriaBuilder.conjunction();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            if (dateEmission != null && dateEcheance != null) {

                try {
                    Date filterDate1 = dateFormat.parse(dateEmission);
                    Date filterDate2 = dateFormat.parse(dateEcheance);
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.between(root.get("dateEmission"), filterDate1, filterDate2)
                    );
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
            } else if (dateEmission != null) {
                try {
                    Date filterDate1 = dateFormat.parse(dateEmission);
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("dateEmission"), filterDate1)
                    );
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }

            } else if (dateEcheance != null) {
                try {
                    Date filterDate2 = dateFormat.parse(dateEcheance);
                    predicate = criteriaBuilder.and(
                            predicate,
                            criteriaBuilder.equal(root.get("dateEcheance"), filterDate2)
                    );
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }

            }

            return predicate;
        };
        }

    // End user code
    }


