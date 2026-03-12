package com._lucassena.certification_api.modules.students.entities;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnswerCertificationsEntity {

  private UUID id;
  private UUID certificationId;
  private UUID studentId;
  private UUID questionId;
  private UUID answerID;
  private boolean isCorrect;

}
