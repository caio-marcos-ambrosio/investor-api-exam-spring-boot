package com.flora.investment.dto.input;

import com.flora.investment.dto.request.CreateInvestorRequestDTO;

public record CreateInvestorInputDTO (
  String name,
  Double investedValue
){
  public CreateInvestorInputDTO(CreateInvestorRequestDTO input){
    this(input.name(), input.investedValue());
  }
}
