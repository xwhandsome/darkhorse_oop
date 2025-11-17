package cn.edu.njupt.interface2;

public class ClassDataInterImpl1 implements ClassDatainter{
    private Student[] allstudents;
    public ClassDataInterImpl1(Student[] allstudents) {
        this.allstudents = allstudents;
    }
    @Override
    public void printAllStudentInfo() {
        System.out.println("所有学生的信息：");
        for (int i = 0; i < allstudents.length; i++) {
            Student s = allstudents[i];
            System.out.println(s.getName() + " " + s.getSex() + " " + s.getScore());
        }
    }

    @Override
    public void printAverageScore() {
        System.out.println("所有学生的平均分：");
        double sum = 0;
        for (int i = 0; i < allstudents.length; i++) {
            Student s = allstudents[i];
            sum += s.getScore();
        }
        System.out.println(sum / allstudents.length);
    }
}
