package com.flora.investment.dto.output;

public record InvestOrRedeemOutputDTO(
  String investorName,
  Double oldInvestedValue,
  Double newInvestedValue
){

}