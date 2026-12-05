package game.model.Factory;

import game.model.*;

import java.time.LocalDate;
import java.util.*;

public class FactoryTest {

    public static void main(String[] args) {

        // 1. Skapa en student
        StudentFactory studentFactory = new StudentFactory();

        Student student = studentFactory.createStudent("TDA367");

        System.out.println("===== STUDENT =====");
        System.out.println("Name: " + student.getName());
        System.out.println("ID: " + student.getId());


        // 2. Skapa frågor och svar
        Map<Integer, String> questions = new HashMap<>();

        questions.put(1, "Answer to question 1");
        questions.put(2, "Answer to question 2");
        questions.put(3, "Answer to question 3");
        questions.put(4, "Answer to question 4");
        questions.put(5, "Answer to question 5");


        // 3. Skapa ett level
        Set<RandomizationType> randomizationTypes =
                new HashSet<>();

        Level level = new Level(
                1,
                false,
                ExamType.PROGRAMMING,
                300,
                1,
                randomizationTypes
        );

        level.setDate(LocalDate.of(2026, 12, 1));


        // 4. Skapa en tenta
        ExamFactory examFactory = new ExamFactory();

        Exam exam = examFactory.CreateExam(
                level,
                student,
                questions
        );


        // 5. Skriv ut resultatet
        System.out.println("\n===== EXAM =====");

        System.out.println("Exam category: " +
                exam.getExamCategory());

        System.out.println("Exam date: " +
                exam.getDate());

        System.out.println("Exam status: " +
                exam.getExamStatus());


        // 6. Skriv ut försättsbladet
        CoverSheet cover = exam.getCoverSheet();

        System.out.println("\n===== COVER SHEET =====");

        System.out.println("Student ID: " +
                cover.getStudentID());

        System.out.println("Date: " +
                cover.getDate());

        System.out.println("Number of sheets: " +
                cover.getSheetsAmount());

        System.out.println("Answered questions: " +
                cover.getAnsweredQuestions());

        System.out.println("Invigilator approval: " +
                cover.getInvigilatorApproval());

        System.out.println("Student approval: " +
                cover.getStudentApproval());


        // 7. Skriv ut alla svarspapper
        System.out.println("\n===== ANSWER SHEETS =====");

        for (AnswerSheet sheet : exam.getAnswerSheets()) {

            System.out.println("Question: " +
                    sheet.getQuestionNumber());

            System.out.println("Page: " +
                    sheet.getPageNumber());

            System.out.println("Answer: " +
                    sheet.getAnswer());

            System.out.println("Anonymous code: " +
                    sheet.getAnonymousCode());

            System.out.println("-------------------------");
        }
    }
}