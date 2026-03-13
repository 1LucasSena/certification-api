package com._lucassena.certification_api.modules.students.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionsAnswersDTO {

  private String questionId;
  private String alternativeId;
  private Boolean isCorrect;

}
