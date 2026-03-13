package com._lucassena.certification_api.modules.students.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com._lucassena.certification_api.modules.students.dto.StudentCertificationAnswersDTO;
import com._lucassena.certification_api.modules.students.dto.VerifyHasCertificationDTO;
import com._lucassena.certification_api.modules.students.useCases.StudentCertificationAnswersUseCase;
import com._lucassena.certification_api.modules.students.useCases.VerifyIfHasCertificationUseCase;

@RestController
@RequestMapping("/students")
public class StudentController {

  @Autowired
  private VerifyIfHasCertificationUseCase verifyHasCertificationUseCase;

  @Autowired
  private StudentCertificationAnswersUseCase studentCertificationAnswersUseCase;

  @PostMapping("/verifyIfHasCertification")
  public String verifyIfHasCertification(@RequestBody VerifyHasCertificationDTO verifyHasCertificationDTO) {

    System.out.println("Received request: " + verifyHasCertificationDTO);
    boolean hasCertification = verifyHasCertificationUseCase.execute(verifyHasCertificationDTO);

    if (hasCertification) {
      return "Usuario ja fez a prova";
    }
    return "Usuario pode fazer a prova";
  }

  @PostMapping("certification/answer")
  public ResponseEntity<Object> certificationAnswer(
      @RequestBody StudentCertificationAnswersDTO studentCertificationAnswersDTO) {
    try {
      var result = studentCertificationAnswersUseCase.execute(studentCertificationAnswersDTO);
      return ResponseEntity.ok().body(result);
    } catch (Exception e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }
}
