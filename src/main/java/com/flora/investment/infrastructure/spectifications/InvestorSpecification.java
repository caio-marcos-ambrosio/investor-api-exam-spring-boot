package com.flora.investment.infrastructure.spectifications;

import org.springframework.data.jpa.domain.Specification;

import com.flora.investment.infrastructure.entities.InvestorEntity;

public class InvestorSpecification {
  public static Specification<InvestorEntity> withName(String name) {
    return (root, query, cb) -> name == null ? null
        : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
  }

  public static Specification<InvestorEntity> withMinValue(Double minValue) {
    return (root, query, cb) -> minValue == null ? null
        : cb.greaterThanOrEqualTo(root.get("investedValue"), minValue);
  }

  public static Specification<InvestorEntity> withMaxValue(Double maxValue) {
    return (root, query, cb) -> maxValue == null ? null
        : cb.lessThanOrEqualTo(root.get("investedValue"), maxValue);
  }
}