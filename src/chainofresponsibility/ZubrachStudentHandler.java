package chainofresponsibility;
import decorator.Student;
import factory.ConstantsStudentTypes;

public class ZubrachStudentHandler extends SolutionHandler {
    @Override
    public void handleSolution(Student student) {
        if (student.getType().equals(ConstantsStudentTypes.ZUBRACH)) {
            System.out.println("Преподавателят разпредели работата на студента в: " + ConstantsPiles.PILE1);
        } else if (handler != null) {
            handler.handleSolution(student);
        }
    }
}