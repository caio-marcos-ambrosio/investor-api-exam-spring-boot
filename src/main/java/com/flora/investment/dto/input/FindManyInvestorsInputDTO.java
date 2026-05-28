package com.flora.investment.dto.input;

import com.flora.investment.dto.query.FindManyInvestorsQueryDTO;

public record FindManyInvestorsInputDTO(
  String name,
  Double minValue,
  Double maxValue
) {
  public FindManyInvestorsInputDTO(FindManyInvestorsQueryDTO query){
    this(query.name(), query.minValue(), query.maxValue());
  }
}
