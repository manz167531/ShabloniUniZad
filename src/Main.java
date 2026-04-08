import singleton.University;
import factory.*;
import decorator.*;
import chainofresponsibility.*;

public class Main {
    public static void main(String[] args) {
        //Започваме контролното
        University university = University.getInstance();
        university.startExam();
        System.out.println("--------------------------------------------------");

        //Създаваме Фабрика за задачи
        TaskFactory factory = new TaskTypeFactory();

        //Какво се случва при студент тарикат
        System.out.println("Влиза първият студент...");
        Student stu1 = new TarikatStudent();

        //factory-то получава задачата
        Task task1 = factory.createTask(stu1.getType());
        System.out.println("Получава " + task1.getTaskDescription());

        //Decorator: добавяме колкото и които суперсили искаме
        stu1 = new InfraredVisionDecorator(stu1);
        stu1 = new InfraredVisionDecorator(stu1);
        stu1 = new TelepathyDecorator(stu1);
        stu1.solveTask();
        System.out.println();

        //Какво се случва при студент зубрач
        System.out.println("Влиза вторият студент...");
        Student stu2 = new ZubrachStudent();
        Task task2 = factory.createTask(stu2.getType());
        System.out.println("Получава " + task2.getTaskDescription());

        stu2 = new ForeheadWrinkleDecorator(stu2);
        stu2.solveTask();
        System.out.println();

        System.out.println("--------------------------------------------------");
        System.out.println("Студентите предават работите си на преподавателя...");

        //Какво се случва при студент калитко
        System.out.println("Влиза третият студент...");
        Student stu3 = new KalitkoStudent();
        Task task3 = factory.createTask(stu3.getType());
        System.out.println("Получава " + task3.getTaskDescription());

        stu3 = new ForeheadWrinkleDecorator(stu3);
        stu3 = new TelepathyDecorator(stu3);
        stu3.solveTask();

        System.out.println();
        System.out.println("--------------------------------------------------");
        System.out.println("Студентите предават работите си на преподавателя...");

        // 4. Chain of Responsibility - Настройваме веригата
        SolutionHandler handler1 = new ZubrachStudentHandler();
        SolutionHandler handler2 = new TarikatStudentHandler();
        SolutionHandler handler3 = new KalitkoStudentHandler();

        handler1.setNextHandler(handler2);
        handler2.setNextHandler(handler3);

        // Преподавателят филтрира
        handler1.handleSolution(stu1);
        handler1.handleSolution(stu2);
        handler1.handleSolution(stu3);

    }
}