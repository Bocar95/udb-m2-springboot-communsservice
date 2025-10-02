package com.udb.communs.kafka;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanCreatedEvent {
  private Long loanId;
  private Double montant;
  private Integer duree;
  private Double taux;
}
