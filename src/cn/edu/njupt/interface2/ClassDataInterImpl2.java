package cn.edu.njupt.interface2;

public class ClassDataInterImpl2 implements ClassDatainter{
    private Student[] allstudents;
    public ClassDataInterImpl2(Student[] allstudents) {
        this.allstudents = allstudents;
    }

    @Override
    public void printAllStudentInfo() {
        int maleCount = 0;
        int femaleCount = 0;
        for (int i = 0; i < allstudents.length; i++) {
            Student s = allstudents[i];
            System.out.println(s.getName() + " " + s.getSex() + " " + s.getScore());
            if (allstudents[i].getSex() == '男') {
                maleCount++;
            } else {
                femaleCount++;
            }
        }
        System.out.println("男生人数：" + maleCount);
        System.out.println("女生人数：" + femaleCount);
    }

    @Override
    public void printAverageScore() {
        System.out.println("所有学生的平均分：");
        Student s1 = allstudents[0];
        double sum = 0;
        double minScore = s1.getScore();
        double maxScore = s1.getScore();
        for (int i = 0; i < allstudents.length; i++) {
            Student s = allstudents[i];
            sum += s.getScore();
            if (s.getScore() < minScore) {
                minScore = s.getScore();
            }
            if (s.getScore() > maxScore) {
                maxScore = s.getScore();
            }
        }
        System.out.println((sum - minScore - maxScore) / (allstudents.length - 2));

    }
}
