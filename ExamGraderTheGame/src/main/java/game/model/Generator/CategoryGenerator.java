package game.model.Generator;

import game.model.ExamType;

public class CategoryGenerator {
    public static String Generate(ExamType examType){
        if(examType== ExamType.PROGRAMMING){
            return "TDA367";
        }
        else if(examType== ExamType.MATH){return "MVE665";}
        return "MUL123";
    }
}

