package game.model.Factory;

import com.almasb.fxgl.physics.box2d.particle.VoronoiDiagram;
import game.model.Generator.IDGenerator;
import game.model.Generator.NameGenerator;
import game.model.Student;

public class StudentFactory {
    Student student;
    private final NameGenerator nameGenerator;
    private final IDGenerator idGenerator;

    public StudentFactory(IDGenerator idGenerator) {
        this.idGenerator = new IDGenerator();
        this.nameGenerator = new NameGenerator();
    }
    public Student createStudent(){
        String name = nameGenerator.GenerateName();
        String id = idGenerator.generateID();
        return new Student(name, id);
    }





}
