package com.example.mscourier.specification;

import com.example.mscourier.criteria.CourierCriteria;
import com.example.mscourier.dao.entity.CourierEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class CourierSpecification {

    private CourierSpecification() {
    }

    public static Specification<CourierEntity> filterBy(CourierCriteria criteria) {

        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getFirstName() != null &&
                    !criteria.getFirstName().isBlank()) {

                predicates.add(
                        cb.like(
                                cb.lower(root.get("firstName")),
                                "%" + criteria.getFirstName().toLowerCase() + "%"
                        )
                );
            }

            if (criteria.getLastName() != null &&
                    !criteria.getLastName().isBlank()) {

                predicates.add(
                        cb.like(
                                cb.lower(root.get("lastName")),
                                "%" + criteria.getLastName().toLowerCase() + "%"
                        )
                );
            }

            if (criteria.getPhoneNumber() != null &&
                    !criteria.getPhoneNumber().isBlank()) {

                predicates.add(
                        cb.equal(root.get("phoneNumber"), criteria.getPhoneNumber())
                );
            }

            if (criteria.getStatus() != null) {
                predicates.add(
                        cb.equal(root.get("status"), criteria.getStatus())
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}