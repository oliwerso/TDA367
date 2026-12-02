package game.model.Factory;

import game.model.*;
import game.model.Generator.DateGenerator;
import game.model.Generator.NumberGenerator;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class CoverSheetFactory {
    private NumberGenerator numberGenerator;
    private DateGenerator dateGenerator;



    public CoverSheet CreateCoverSheet(Level level,int answerSheets, Student student, boolean invigilator) {
        CoverSheet coverSheet = new CoverSheet();

        Set<RandomizationType> RSTypes =
                level.getRandomizationTypes();

        //Vem tillhandhåller alla tentafrågor?
        //TODO: Tillägg av chans att göra en randomization

        coverSheet.setSheetsAmount(
                this.GenerateSheetsAmount(RSTypes,answerSheets));
        coverSheet.setAnsweredQuestions(
                this.GenerateAnsweredQuestions());
        coverSheet.setDate(this.GenerateDate(RSTypes, level)); //Date
        coverSheet.setStudentID(student.getId());

        coverSheet.setInvigilatorApproval(invigilator);
        coverSheet.setStudentApproval(student.getApproval());

        return coverSheet;
    }

    private LocalDate GenerateDate(Set<RandomizationType> RSTypes, Level level) {
        return RSTypes.contains(RandomizationType.DATE)
                ? dateGenerator.Generate()
                : level.getDate();
    }
    private int GenerateSheetsAmount(Set<RandomizationType> RSTypes, int Amount){
        return RSTypes.contains(RandomizationType.SHEETS_AMOUNT)
                ? NumberGenerator.GenerateAmountofSheet(Amount)
                : Amount;
    }

    private List<Boolean> GenerateAnsweredQuestions(){
        return List.of();
    }
    private String studentIdGenerator(){
        return "";
    }

    private Boolean GenerateInvigilatorApproval(boolean invigilator){
        return invigilator;

    }

    private Boolean GenerateStudentApproval(boolean studentApproval){
        return studentApproval;
    }

}
