package com.example.point.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PointHistoryDTO {
  private Long id;
  private Long memberId; //member_id
  private Long amount;
  private String type;
  private LocalDateTime createdAt; //created_at
}