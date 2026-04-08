package decorator;
import factory.ConstantsStudentTypes;

public class TarikatStudent implements Student {
    @Override
    public void solveTask() {
        System.out.print(getType()+" студент започва да решава...");
        System.out.println();
    }

    @Override
    public String getType() {
        return ConstantsStudentTypes.TARIKAT;
    }
}