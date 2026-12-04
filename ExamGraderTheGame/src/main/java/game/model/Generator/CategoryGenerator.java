package game.model.Generator;

import game.model.ExamType;

public class CategoryGenerator {
    public static String Generate(ExamType examType){
        if(examType== examType.PROGRAMMING){
            return "TDA367";
        }
        else if(examType== examType.MATH){return "MVE665";}
        return "Multiplechice";
    }
}

