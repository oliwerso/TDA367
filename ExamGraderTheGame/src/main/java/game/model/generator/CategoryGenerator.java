package game.model.generator;

import game.model.ExamType;

public class CategoryGenerator {
    public static String generate(ExamType examType){
        if(examType== ExamType.PROGRAMMING){
            return "TDA367";
        }
        else if(examType== ExamType.MATH){return "MVE665";}
        return "MUL123";
    }
}

