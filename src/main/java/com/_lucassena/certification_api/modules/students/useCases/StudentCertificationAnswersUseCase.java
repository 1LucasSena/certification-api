package com._lucassena.certification_api.modules.students.useCases;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com._lucassena.certification_api.modules.questions.entities.QuestionEntity;
import com._lucassena.certification_api.modules.questions.repositories.QuestionRepository;
import com._lucassena.certification_api.modules.students.dto.StudentCertificationAnswersDTO;
import com._lucassena.certification_api.modules.students.dto.VerifyHasCertificationDTO;
import com._lucassena.certification_api.modules.students.entities.AnswersCertificationEntity;
import com._lucassena.certification_api.modules.students.entities.CertificationStudentEntity;
import com._lucassena.certification_api.modules.students.entities.StudentEntity;
import com._lucassena.certification_api.modules.students.repositories.CertificationStudentRepository;
import com._lucassena.certification_api.modules.students.repositories.StudentRepository;

@Service
public class StudentCertificationAnswersUseCase {

  @Autowired
  private StudentRepository studentRepository;

  @Autowired
  private QuestionRepository questionRepository;

  @Autowired
  private CertificationStudentRepository certificationStudentRepository;

  @Autowired
  private VerifyIfHasCertificationUseCase verifyIfHasCertificationUseCase;

  public CertificationStudentEntity execute(StudentCertificationAnswersDTO dto) throws Exception {

    var hasCertification = this.verifyIfHasCertificationUseCase
        .execute(new VerifyHasCertificationDTO(dto.getEmail(), dto.getTechnology()));
    if (hasCertification) {
      throw new Exception("Voce ja retirou sua certificação");
    }

    List<QuestionEntity> questionsEntity = questionRepository.findByTechnology(dto.getTechnology());
    List<AnswersCertificationEntity> answersCertificationEntities = new ArrayList<>();

    AtomicInteger correctAnswers = new AtomicInteger(0);

    var student = studentRepository.findByEmail(dto.getEmail());
    UUID studentID;
    if (student.isEmpty()) {
      var studentCreated = StudentEntity.builder().email(dto.getEmail()).build();
      studentCreated = studentRepository.save(studentCreated);
      studentID = studentCreated.getId();
    } else {
      studentID = student.get().getId();
    }

    dto.getQuestions().stream().forEach(questionAnswer -> {
      var question = questionsEntity.stream()
          .filter(q -> q.getId().equals(UUID.fromString(questionAnswer.getQuestionId())))
          .findFirst().get();

      var findCorrectAlternative = question.getAlternatives().stream()
          .filter(alt -> alt.isCorrect()).findFirst().get();

      if (findCorrectAlternative.getId().equals(UUID.fromString(questionAnswer.getAlternativeId()))) {
        questionAnswer.setIsCorrect(true);
        correctAnswers.incrementAndGet();
      } else {
        questionAnswer.setIsCorrect(false);
      }

      var answersCertificationEntity = AnswersCertificationEntity.builder()
          .answerID(UUID.fromString(questionAnswer.getAlternativeId()))
          .questionID(UUID.fromString(questionAnswer.getQuestionId()))
          .isCorrect(questionAnswer.getIsCorrect())
          .studentID(studentID)
          .build();

      answersCertificationEntities.add(answersCertificationEntity);
    });

    CertificationStudentEntity certificationStudentEntity = CertificationStudentEntity.builder()
        .technology(dto.getTechnology())
        .studentID(studentID)
        .grade(correctAnswers.get())
        .build();

    var certificationCreated = certificationStudentRepository.save(certificationStudentEntity);

    answersCertificationEntities.forEach(answer -> {
      answer.setCertificationStudentEntity(certificationCreated);
      answer.setCertificationID(certificationCreated.getId());
    });

    certificationCreated.setAnswersCertificationsEntities(answersCertificationEntities);

    return certificationStudentRepository.save(certificationCreated);
  }
}
