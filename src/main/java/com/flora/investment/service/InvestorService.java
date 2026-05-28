package com.flora.investment.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.flora.investment.dto.input.CreateInvestorInputDTO;
import com.flora.investment.dto.input.FindManyInvestorsInputDTO;
import com.flora.investment.dto.input.InvestOrRedeemInputDTO;
import com.flora.investment.dto.output.InvestOrRedeemOutputDTO;
import com.flora.investment.dto.output.InvestorOutputDTO;
import com.flora.investment.infrastructure.entities.InvestorEntity;
import com.flora.investment.infrastructure.exceptions.ConflictException;
import com.flora.investment.infrastructure.exceptions.NotFoundException;
import com.flora.investment.infrastructure.repositories.InvestorRepository;
import com.flora.investment.infrastructure.spectifications.InvestorSpecification;

@Service
public class InvestorService {
  @Autowired
  InvestorRepository repository;

  public InvestorOutputDTO createInvestor(CreateInvestorInputDTO investor) {
    InvestorEntity createdInvestor = repository.save(new InvestorEntity(investor));

    return new InvestorOutputDTO(
      createdInvestor
    );
  }

  public List<InvestorEntity> findManyInvestors(FindManyInvestorsInputDTO input) {
    Specification<InvestorEntity> spec = Specification
      .where(InvestorSpecification.withName(input.name()))
      .and(InvestorSpecification.withMinValue(input.minValue()))
      .and(InvestorSpecification.withMaxValue(input.maxValue())
    );
    
    return repository.findAll(spec);
  }

  public InvestorOutputDTO findInvestorById(Long id){
    InvestorEntity investor = findById(id);

    return new InvestorOutputDTO(investor);
  }

  public void delete(Long id){
    InvestorEntity investor = findById(id);

    repository.delete(investor);
  }

  public InvestOrRedeemOutputDTO investValue(
    InvestOrRedeemInputDTO input
  ){
    InvestorEntity investor = findById(input.id());

    Double oldInvestedValue = investor.getInvestedValue();
    Double newInvestedValue = investor.getInvestedValue() + input.value();

    investor.setInvestedValue(newInvestedValue);

    repository.save(investor);

    return new InvestOrRedeemOutputDTO(
      investor.getName(),
      oldInvestedValue,
      newInvestedValue
    );
  }

  public InvestOrRedeemOutputDTO redeemValue(
    InvestOrRedeemInputDTO input
  ){
    InvestorEntity investor = findById(input.id());

    Double oldInvestedValue = investor.getInvestedValue();
    Double newInvestedValue = investor.getInvestedValue() - input.value();

    if (newInvestedValue < 0) throw new ConflictException("Não é possível tirar mais dinheiro do investimento do que você tem investido");

    investor.setInvestedValue(newInvestedValue);

    repository.save(investor);

    return new InvestOrRedeemOutputDTO(
      investor.getName(),
      oldInvestedValue,
      newInvestedValue
    );
  }

  private InvestorEntity findById(Long id){
    InvestorEntity investor = repository.findById(id).orElseThrow(() -> {
      throw new NotFoundException("Investidor não foi encontrado");
    });

    return investor;
  }
}