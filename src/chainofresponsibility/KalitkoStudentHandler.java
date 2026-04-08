package chainofresponsibility;
import decorator.Student;
import factory.ConstantsStudentTypes;

public class KalitkoStudentHandler extends SolutionHandler {
    @Override
    public void handleSolution(Student student) {
        if (student.getType().equals(ConstantsStudentTypes.KALITKO)) {
            System.out.println("Преподавателят разпредели работата на студента в: " + ConstantsPiles.PILE3);
        } else if (handler != null) {
            handler.handleSolution(student);
        }
    }
}