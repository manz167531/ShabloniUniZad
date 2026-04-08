package chainofresponsibility;
import decorator.Student;
import factory.ConstantsStudentTypes;

public class TarikatStudentHandler extends SolutionHandler {
    @Override
    public void handleSolution(Student student) {
        if (student.getType().equals(ConstantsStudentTypes.TARIKAT)) {
            System.out.println("Преподавателят разпредели работата на студента в: " + ConstantsPiles.PILE2);
        } else if (handler != null) {
            handler.handleSolution(student);
        }
    }
}