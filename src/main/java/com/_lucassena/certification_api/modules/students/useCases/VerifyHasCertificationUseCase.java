package com._lucassena.certification_api.modules.students.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com._lucassena.certification_api.modules.students.dto.VerifyHasCertificationDTO;
import com._lucassena.certification_api.modules.students.repositories.CertificationStudentRepository;

@Service
public class VerifyHasCertificationUseCase {

  @Autowired
  private CertificationStudentRepository certificationStudentRepository;

  public boolean execute(VerifyHasCertificationDTO dto) {

    var results = certificationStudentRepository.findByStudentEmailAndTechnology(dto.getEmail(), dto.getTechnology());
    if (!results.isEmpty()) {
      return true;
    }
    return false;
  }

}
