package com._lucassena.certification_api.modules.students.useCases;

import org.springframework.stereotype.Service;

import com._lucassena.certification_api.modules.students.dto.VerifyHasCertificationDTO;

@Service
public class VerifyHasCertificationUseCase {

  public boolean execute(VerifyHasCertificationDTO dto) {

    if (dto.getEmail().equals("1lucassena@gmail.com") && dto.getTechnology().equals("Java")) {
      return true;
    }

    return false;
  }

}
