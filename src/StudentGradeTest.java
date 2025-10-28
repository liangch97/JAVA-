class DataTooSmallException extends Exception {
    public DataTooSmallException(String message) {
        super(message);
    }
}

class DataTooLargeException extends Exception {
    public DataTooLargeException(String message) {
        super(message);
    }
}

class Student {
    private int grade;

    public void setGrade(int grade) throws DataTooSmallException, DataTooLargeException {
        if (grade < 0) {
            throw new DataTooSmallException("数据太小异常: 成绩不能小于 0，输入值为 " + grade);
        }
        if (grade > 100) {
            throw new DataTooLargeException("数据太大异常: 成绩不能大于 100，输入值为 " + grade);
        }
        this.grade = grade;
    }

    public int getGrade() {
        return grade;
    }
}

public class StudentGradeTest {
    public static void main(String[] args) {
        Student student = new Student();
        int[] testGrades = {85, -10, 120, 0, 100, 55};

        for (int testGrade : testGrades) {
            try {
                student.setGrade(testGrade);
                System.out.println("成绩 " + testGrade + " 设置成功！当前成绩: " + student.getGrade());
            } catch (DataTooSmallException e) {
                System.out.println(e.getMessage());
            } catch (DataTooLargeException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
