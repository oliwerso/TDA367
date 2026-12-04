package game.model.Factory;

import game.model.*;
import game.model.Generator.DateGenerator;
import game.model.Generator.NumberGenerator;
import game.model.Generator.RandomGenerator;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;


public class CoverSheetFactory {
    private NumberGenerator numberGenerator;
    private DateGenerator dateGenerator;
    private RandomGenerator randomGenerator;
    public double Probability = 0.2; //TODO: slumpa chansen av slump av antalet fel. lägg det i level

    public CoverSheet CreateCoverSheet(Level level, Student student, List<Boolean> questions, int size) {
        CoverSheet coverSheet = new CoverSheet();

        Set<RandomizationType> RSTypes = level.getRandomizationTypes();

        coverSheet.setSheetsAmount(this.GenerateSheetsAmount(RSTypes,size));
        coverSheet.setAnsweredQuestions(this.GenerateAnsweredQuestions(RSTypes, questions));

        coverSheet.setDate(this.GenerateDate(RSTypes, level)); //Date

        coverSheet.setStudentID(student.getId());

        coverSheet.setInvigilatorApproval(GenerateInvigilatorApproval(RSTypes));
        coverSheet.setStudentApproval(GenerateStudentApproval(RSTypes));

        return coverSheet;
    }

    private LocalDate GenerateDate(Set<RandomizationType> RSTypes, Level level) {
        if(RSTypes.contains(RandomizationType.DATE) && randomGenerator.happens(Probability)) {
            return dateGenerator.Generate();
        }

        return level.getDate();

    }
    private int GenerateSheetsAmount(Set<RandomizationType> RSTypes, int Amount){
        if(RSTypes.contains(RandomizationType.SHEETS_AMOUNT) && randomGenerator.happens(Probability)) {
            return NumberGenerator.GenerateAmountofSheet(Amount);
        }

        return Amount;

    }

    private List<Boolean> GenerateAnsweredQuestions(Set<RandomizationType> RSTypes, List<Boolean> answeredQuestions) {
        if(RSTypes.contains(RandomizationType.INVIGILATOR_APPROVAL) && randomGenerator.happens(Probability)) {
            int index = randomGenerator.generateInt(0, answeredQuestions.size());
            answeredQuestions.set(index, !answeredQuestions.get(index));
        }


        return answeredQuestions;

    }

    private String studentIdGenerator(Set<RandomizationType> RSTypes){
        if(RSTypes.contains(RandomizationType.INVIGILATOR_APPROVAL) && randomGenerator.happens(Probability)) {

        }

        return "";
    }

    private Boolean GenerateInvigilatorApproval(Set<RandomizationType> RSTypes){

        boolean invigilator;

        if(RSTypes.contains(RandomizationType.INVIGILATOR_APPROVAL) && randomGenerator.happens(Probability)) {
            invigilator = randomGenerator.generateBoolean();
        }
        else{
            invigilator = true;
        }
        return invigilator;
    }

    private Boolean GenerateStudentApproval(Set<RandomizationType> RSTypes){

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
