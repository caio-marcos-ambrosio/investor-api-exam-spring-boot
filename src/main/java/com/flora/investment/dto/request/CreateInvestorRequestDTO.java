package com.flora.investment.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateInvestorRequestDTO (
  @NotBlank
  @Size(min = 3, max = 120)
  String name,

  @Min(0)
  Double investedValue
){
  public CreateInvestorRequestDTO {
    if (investedValue == null) {
      investedValue = 0.0;
    }
  }
}
