package factory;

public class TaskTypeFactory extends TaskFactory {
    @Override
    public Task createTask(String studentType) {
        if (studentType.equals(ConstantsStudentTypes.ZUBRACH)) {
            return new MisleadingTask();
        } else if (studentType.equals(ConstantsStudentTypes.TARIKAT)) {
            return new ShortTask();
        } else if (studentType.equals(ConstantsStudentTypes.KALITKO)) {
            return new FamiliarTask();
        }
        throw new IllegalArgumentException("Непознат тип студент!");
    }
}