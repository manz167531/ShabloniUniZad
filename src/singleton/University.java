package singleton;

public class University {
    private static University university;
    private final String name = "Пловдивски Университет";

    private University() {

    }

    public static synchronized University getInstance() { //twa koeto gospodin Doichev obqsnqwashe po lekcii (za synchronized)
        if (university == null) {
            university = new University();
        }
        return university;
    }

    public void conductExam() {
        System.out.println("Контролното в " + name + " започна!");
    }
}