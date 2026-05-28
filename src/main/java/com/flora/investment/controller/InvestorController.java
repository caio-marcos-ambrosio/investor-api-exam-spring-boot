package com.flora.investment.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.flora.investment.dto.input.CreateInvestorInputDTO;
import com.flora.investment.dto.input.FindManyInvestorsInputDTO;
import com.flora.investment.dto.input.InvestOrRedeemInputDTO;
import com.flora.investment.dto.output.DeleteInvestorOutputDTO;
import com.flora.investment.dto.output.InvestOrRedeemOutputDTO;
import com.flora.investment.dto.output.InvestorOutputDTO;
import com.flora.investment.dto.query.FindManyInvestorsQueryDTO;
import com.flora.investment.dto.request.CreateInvestorRequestDTO;
import com.flora.investment.infrastructure.entities.InvestorEntity;
import com.flora.investment.service.InvestorService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@RestController
@RequestMapping("/investidores")
public class InvestorController {
  @Autowired
  InvestorService service;

  @GetMapping
  public ResponseEntity<List<InvestorEntity>> findManyInvestors(
    @ModelAttribute
    FindManyInvestorsQueryDTO query
  ) {
    return ResponseEntity.ok(
      service.findManyInvestors(new FindManyInvestorsInputDTO(query))
    );
  }

  @GetMapping("/{id}")
  public ResponseEntity<InvestorOutputDTO> findInvestor(
    @PathVariable
    Long id
  ) {
    return ResponseEntity.ok(
      service.findInvestorById(id)
    );
  }

  @PostMapping
  public ResponseEntity<InvestorOutputDTO> createInvestor(
    @RequestBody
    @Valid
    CreateInvestorRequestDTO input
  ) {
    return ResponseEntity
      .status(HttpStatus.CREATED.value())
      .body(
        service.createInvestor(new CreateInvestorInputDTO(input))
      );
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<DeleteInvestorOutputDTO> delete(
    @PathVariable
    Long id
  ) {
    service.delete(id);

    return ResponseEntity.ok(
      new DeleteInvestorOutputDTO("Investidor deletado com sucesso", HttpStatus.OK.value())
    );
  }

  @PatchMapping("/{id}/investir/{value}")
  public ResponseEntity<InvestOrRedeemOutputDTO> investMoreValue(
    @PathVariable
    Long id,

    @PathVariable
    @Valid
    @NotNull
    @Min(0)
    Double value
  ){
    return ResponseEntity.ok(
      service.investValue(new InvestOrRedeemInputDTO(id, value))
    );
  }

  @PatchMapping("/{id}/retirar/{value}")
  public ResponseEntity<InvestOrRedeemOutputDTO> redeemValue(
    @PathVariable
    Long id,

    @PathVariable
    @Valid
    @NotNull
    @Min(0)
    Double value
  ){
    return ResponseEntity.ok(
      service.redeemValue(new InvestOrRedeemInputDTO(id, value))
    );
  }
}
