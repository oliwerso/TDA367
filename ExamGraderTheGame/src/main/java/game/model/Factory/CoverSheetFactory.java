package game.model.Factory;

import game.model.*;
import game.model.Generator.DateGenerator;
import game.model.Generator.IDGenerator;
import game.model.Generator.NumberGenerator;
import game.model.Generator.RandomGenerator;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;


public class CoverSheetFactory {
    private DateGenerator dateGenerator;
    private RandomGenerator randomGenerator;
    private IDGenerator idGenerator;
    public double Probability = 0.2; //TODO: slumpa chansen av slump av antalet fel. lägg det i level


<<<<<<< Updated upstream:ExamGraderTheGame/src/main/java/game/model/Factory/CoverSheetFactory.java
    public CoverSheet CreateCoverSheet(Level level, Student student, List<Boolean> questions, int size, String courseCode) {

        CoverSheet coverSheet = new CoverSheet();
        this.dateGenerator = new DateGenerator();
        this.randomGenerator = new RandomGenerator();
        this.idGenerator = new IDGenerator();
=======
    public CoverSheet createCoverSheet(Level level, Student student, List<Boolean> questions, int size, String courseCode) {
        dateGenerator = new DateGenerator();
        randomGenerator = new RandomGenerator();
        idGenerator = new IDGenerator();
>>>>>>> Stashed changes:ExamGraderTheGame/src/main/java/game/model/factory/CoverSheetFactory.java
        Set<RandomizationType> RSTypes = level.getRandomizationTypes();

        coverSheet.setSheetsAmount(this.generateSheetsAmount(RSTypes,size));
        coverSheet.setAnsweredQuestions(this.generateAnsweredQuestions(RSTypes, questions));

        coverSheet.setDate(this.generateDate(RSTypes, level)); //Date

        coverSheet.setStudentID(generateStudentId(RSTypes, student.getId(), courseCode));

        coverSheet.setInvigilatorApproval(generateInvigilatorApproval(RSTypes));
        coverSheet.setStudentApproval(generateStudentApproval(RSTypes));

        return coverSheet;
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
            return NumberGenerator.GenerateAmountofSheet(Amount);
        }

        return Amount;

    }

    private List<Boolean> generateAnsweredQuestions(Set<RandomizationType> RSTypes, List<Boolean> answeredQuestions) {
        if(RSTypes.contains(RandomizationType.ANSWERS_AMOUNT) && randomGenerator.happens(Probability)) {
            int index = randomGenerator.generateInt(0, answeredQuestions.size()-1);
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
