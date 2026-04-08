package factory;

public class MisleadingTask implements Task {
    @Override
    public String getTaskDescription() {
        return "Подвеждаща задача";
    }
}