package decorator;

public class InfraredVisionDecorator extends StudentDecorator {
    public InfraredVisionDecorator(Student student) {
        super(student);
    }

    @Override
    public void solveTask() {
        super.solveTask();
        System.out.println("Добавена бе суперсила:" + ConstantsPowerTypes.INFRARED);

    }
}