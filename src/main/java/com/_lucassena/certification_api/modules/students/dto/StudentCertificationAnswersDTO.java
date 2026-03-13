package com._lucassena.certification_api.modules.students.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentCertificationAnswersDTO {

  private String email;
  private String technology;
  private List<QuestionsAnswersDTO> questions;
}
