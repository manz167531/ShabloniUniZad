package decorator;

public class ForeheadWrinkleDecorator extends StudentDecorator {
    public ForeheadWrinkleDecorator(Student student) {
        super(student);
    }

    @Override
    public void solveTask() {
        super.solveTask();
        System.out.println("Добавена бе суперсила:" + ConstantsPowerTypes.WRINKLE);

    }
}