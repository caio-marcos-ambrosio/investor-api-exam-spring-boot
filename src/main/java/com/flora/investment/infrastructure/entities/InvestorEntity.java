package com.flora.investment.infrastructure.entities;

import com.flora.investment.dto.input.CreateInvestorInputDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "investor")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InvestorEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "name")
  private String name;

  @Column(name = "invested_value")
  private double investedValue;

  // BUGS PROPOSITAIS
  public InvestorEntity(String name, double investedValue) {
    this.name = name;
    this.investedValue = investedValue;
  }

  public InvestorEntity(CreateInvestorInputDTO  input){
    this.name = input.name();
    this.investedValue = input.investedValue();
  }

  public Long getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public void setValorInvestido(double investedValue) {
    this.investedValue = investedValue;
  }
}
