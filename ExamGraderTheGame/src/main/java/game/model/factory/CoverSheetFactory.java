package game.model.factory;

import game.model.*;
import game.model.generator.DateGenerator;
import game.model.generator.IDGenerator;
import game.model.generator.NumberGenerator;
import game.model.generator.RandomGenerator;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;


public class CoverSheetFactory {
    private final DateGenerator dateGenerator = new DateGenerator();
    private final RandomGenerator randomGenerator = new RandomGenerator();

    public double Probability = 0.2; //TODO: slumpa chansen av slump av antalet fel. lägg det i level


    public CoverSheet createCoverSheet(Level level, Student student, List<Boolean> questions, int size, String courseCode) {

        Set<RandomizationType> RSTypes = level.getRandomizationTypes();

        int sheetsAmount = this.generateSheetsAmount(RSTypes,size);
        List<Boolean> answeredQuestion = this.generateAnsweredQuestions(RSTypes, questions);
        Boolean invApproval = this.generateInvigilatorApproval(RSTypes);
        Boolean stuApproval = this.generateStudentApproval(RSTypes);
        String stuId = this.generateStudentId(RSTypes, student.getId(), courseCode);
        LocalDate date = this.generateDate(RSTypes, level);

        student.setId(stuId);

        return new CoverSheet(answeredQuestion, sheetsAmount, invApproval, stuApproval, student, date);
    }

    //Generating methods

    private LocalDate generateDate(Set<RandomizationType> RSTypes, Level level) {
        if(RSTypes.contains(RandomizationType.DATE) && randomGenerator.happens(Probability)) {
            return dateGenerator.Generate();
        }

        return level.getDate();

    }
    private int generateSheetsAmount(Set<RandomizationType> RSTypes, int Amount){
        if(RSTypes.contains(RandomizationType.SHEETS_AMOUNT) && randomGenerator.happens(Probability)) {
            return NumberGenerator.generateAmountofSheet(Amount);
        }

        return Amount;

    }

    private List<Boolean> generateAnsweredQuestions(Set<RandomizationType> RSTypes, List<Boolean> answeredQuestions) {
        if(RSTypes.contains(RandomizationType.ANSWERS_AMOUNT) && randomGenerator.happens(Probability)) {
            int index = randomGenerator.generateInt(0, answeredQuestions.size()-2);
            answeredQuestions.set(index, !answeredQuestions.get(index));
        }
        return answeredQuestions;

    }

    private String generateStudentId(Set<RandomizationType> RSTypes, String id, String courseCode) {
        if (RSTypes.contains(RandomizationType.STUDENT_ID) && randomGenerator.happens(Probability)) {
            id = IDGenerator.generateIncorrectID(id, courseCode);
        }

        return id;
    }

    private Boolean generateInvigilatorApproval(Set<RandomizationType> RSTypes){

        boolean invigilator;

        if(RSTypes.contains(RandomizationType.INVIGILATOR_APPROVAL) && randomGenerator.happens(Probability)) {
            invigilator = randomGenerator.generateBoolean();
        }
        else{
            invigilator = true;
        }
        return invigilator;
    }

    private Boolean generateStudentApproval(Set<RandomizationType> RSTypes){

        boolean studentApproval;

        if(RSTypes.contains(RandomizationType.STUDENT_APPROVAL) && randomGenerator.happens(Probability)) {
            studentApproval = randomGenerator.generateBoolean();
        }
        else{
            studentApproval = true;
        }
        return studentApproval;
    }

}
