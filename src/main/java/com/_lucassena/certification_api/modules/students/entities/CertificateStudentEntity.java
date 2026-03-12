package com._lucassena.certification_api.modules.students.entities;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CertificateStudentEntity {

  private UUID id;
  private UUID studentId;
  private String tecnology;
  private int score;
  private List<AnswerCertificationsEntity> answerCertificationsEntity;

}
