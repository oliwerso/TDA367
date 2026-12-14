package game.model.factory;

import game.model.generator.IDGenerator;
import game.model.generator.NameGenerator;
import game.model.Student;

public class StudentFactory {
    private final NameGenerator NameGenerator;
    //Behöver student spara exam type då den används av exam och PC

    public StudentFactory() {
        this.NameGenerator = new NameGenerator();
    }
    
    public Student createStudent(String ExamCategory){
        String name = NameGenerator.generateName();
        String id = IDGenerator.generateID(ExamCategory);
        return new Student(name, id);
    }

}
