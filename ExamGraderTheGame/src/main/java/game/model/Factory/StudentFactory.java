package game.model.Factory;

import com.almasb.fxgl.physics.box2d.particle.VoronoiDiagram;
import game.model.Generator.IDGenerator;
import game.model.Generator.NameGenerator;
import game.model.Student;

public class StudentFactory {
    private final NameGenerator nameGenerator;
    private final IDGenerator idGenerator;
    //Behöver student spara exam type då den används av exam och PC


    public StudentFactory(IDGenerator idGenerator, IDGenerator idGenerator1) {
        this.idGenerator = idGenerator1;
        this.nameGenerator = new NameGenerator();
    }

    public Student createStudent(String ExamCategory){
        String name = nameGenerator.GenerateName();
        String id = idGenerator.generateID(ExamCategory);
        return new Student(name, id);
    }

}
