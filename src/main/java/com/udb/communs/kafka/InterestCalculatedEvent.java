package com.udb.communs.kafka;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InterestCalculatedEvent {
  private Long loanId;
  private Boolean success;
  private Double interets;
}