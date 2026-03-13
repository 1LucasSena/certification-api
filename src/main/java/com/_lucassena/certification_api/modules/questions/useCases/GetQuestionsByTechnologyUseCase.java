package com._lucassena.certification_api.modules.questions.useCases;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com._lucassena.certification_api.modules.questions.dto.AlternativeResultDTO;
import com._lucassena.certification_api.modules.questions.dto.QuestionResultDTO;
import com._lucassena.certification_api.modules.questions.repositories.QuestionRepository;

@Service
public class GetQuestionsByTechnologyUseCase {

  @Autowired
  private QuestionRepository questionRepository;

  public List<QuestionResultDTO> execute(String technology) {

    var questions = this.questionRepository.findByTechnology(technology);

    return questions.stream().map(question -> {

      var alternativesDTO = question.getAlternatives().stream()
          .map(alt -> new AlternativeResultDTO(alt.getId(), alt.getDescription()))
          .collect(Collectors.toList());

      return new QuestionResultDTO(
          question.getId(),
          question.getTechnology(),
          question.getDescription(),
          alternativesDTO);
    }).collect(Collectors.toList());
  }
}