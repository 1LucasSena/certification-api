package com._lucassena.certification_api.modules.questions.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com._lucassena.certification_api.modules.questions.dto.QuestionResultDTO;
import com._lucassena.certification_api.modules.questions.useCases.GetQuestionsByTechnologyUseCase;

@RestController
@RequestMapping("/questions")
public class QuestionController {

  @Autowired
  private GetQuestionsByTechnologyUseCase getQuestionsByTechnologyUseCase;

  @GetMapping("/technology/{technology}")
  public List<QuestionResultDTO> findByTechnology(@PathVariable String technology) {
    return this.getQuestionsByTechnologyUseCase.execute(technology);
  }
}