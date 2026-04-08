package decorator;

public class TelepathyDecorator extends StudentDecorator {
    public TelepathyDecorator(Student student) {
        super(student);
    }

    @Override
    public void solveTask() {
        super.solveTask();
        System.out.println("Добавена бе суперсила:" + ConstantsPowerTypes.TELEPATHY);
    }
}