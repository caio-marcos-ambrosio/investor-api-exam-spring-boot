package com.flora.investment.dto.query;

public record FindManyInvestorsQueryDTO(
  String name,
  Double minValue,
  Double maxValue
) {
  
}