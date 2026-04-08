package decorator;

public abstract class StudentDecorator implements Student {
    protected Student decoratedStudent;

    public StudentDecorator(Student decoratedStudent) {
        this.decoratedStudent = decoratedStudent;
    }

    @Override
    public void solveTask() {
        decoratedStudent.solveTask();
    }

    @Override
    public String getType() {
        return decoratedStudent.getType();
    }
}