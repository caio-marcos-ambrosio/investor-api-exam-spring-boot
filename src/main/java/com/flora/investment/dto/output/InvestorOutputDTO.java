package com.flora.investment.dto.output;

import com.flora.investment.infrastructure.entities.InvestorEntity;

public record InvestorOutputDTO(
  Long id,
  String name,
  Double investedValue
) {
  public InvestorOutputDTO(InvestorEntity entity){
    this(entity.getId(), entity.getName(), entity.getInvestedValue());
  }
}
