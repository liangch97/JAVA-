import java.util.ArrayList;
import java.util.List;

abstract class Teacher {
    private final String name;
    private final String title;
    private final double baseSalary;

    protected Teacher(String name, String title, double baseSalary) {
        this.name = name;
        this.title = title;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return String.format("%s(%s): %.2f 元", name, title, calculateSalary());
    }
}

class Professor extends Teacher {
    private final double researchAllowance;

    public Professor(String name, double baseSalary, double researchAllowance) {
        super(name, "教授", baseSalary);
        this.researchAllowance = researchAllowance;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + researchAllowance;
    }
}

class AssociateProfessor extends Teacher {
    private final double classHourAllowance;

    public AssociateProfessor(String name, double baseSalary, double classHourAllowance) {
        super(name, "副教授", baseSalary);
        this.classHourAllowance = classHourAllowance;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + classHourAllowance;
    }
}

class Lecturer extends Teacher {
    private final int teachingHours;
    private final double allowancePerHour;

    public Lecturer(String name, double baseSalary, int teachingHours, double allowancePerHour) {
        super(name, "讲师", baseSalary);
        this.teachingHours = teachingHours;
        this.allowancePerHour = allowancePerHour;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + teachingHours * allowancePerHour;
    }
}

public class TeacherSalaryDemo {
    public static void main(String[] args) {
        List<Teacher> teachers = new ArrayList<>();
        teachers.add(new Professor("张老师", 12000, 5000));
        teachers.add(new AssociateProfessor("李老师", 10000, 2000));
        teachers.add(new Lecturer("王老师", 8000, 40, 120));

        for (Teacher teacher : teachers) {
            System.out.println(teacher);
        }
    }
}
