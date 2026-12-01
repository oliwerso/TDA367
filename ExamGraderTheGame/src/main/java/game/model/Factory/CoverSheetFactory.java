package game.model.Factory;

import game.model.CoverSheet;
import game.model.Student;

import java.time.LocalDate;

public class CoverSheetFactory {


    public CoverSheet CreateCoverSheet(int Sheets, int Answers, LocalDate Date, Student student, boolean Invigilator) {
        CoverSheet coverSheet = new CoverSheet();

        coverSheet.setSheetsAmount(Sheets);
        coverSheet.setAnswersAmount(Answers);
        coverSheet.setDate(Date);
        coverSheet.setStudentID(student.getId());
        coverSheet.setInvigilatorApproval(Invigilator);
        coverSheet.setStudentApproval(student.getApproval());

        return coverSheet;
    }


}
