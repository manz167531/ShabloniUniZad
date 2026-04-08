package chainofresponsibility;
import decorator.Student;

public abstract class SolutionHandler {
    protected SolutionHandler handler;

    public void setNextHandler(SolutionHandler nextHandler) {
        this.handler = nextHandler;
    }

    public abstract void handleSolution(Student student);
}