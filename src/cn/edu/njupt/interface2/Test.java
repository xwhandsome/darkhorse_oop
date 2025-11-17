package cn.edu.njupt.interface2;

public class Test {
    public static void main(String[] args) {
        // 目标：完成接口小目标
        // 定义学生类
        // 准备学生数据

        Student[] allstudents = new Student[10];
        allstudents[0] = new Student("张三", '男', 90);
        allstudents[1] = new Student("李四", '女', 80);
        allstudents[2] = new Student("王五", '男', 70);
        allstudents[3] = new Student("赵六", '女', 60);
        allstudents[4] = new Student("孙七", '男', 50);
        allstudents[5] = new Student("周八", '女', 40);
        allstudents[6] = new Student("吴九", '男', 30);
        allstudents[7] = new Student("郑十", '女', 20);
        allstudents[8] = new Student("王十一", '男', 10);
        allstudents[9] = new Student("张十二", '女', 0);

        // 提供两套业务实现方案
        // 定义一个接口，打印学生信息，打印平均分
        // --定义第一套实现类，输出学生信息，打印平均分
        // --定义第二套实现类，输出学生信息（男女人数），打印平均分（去除最高分和最低分）
        ClassDatainter cdi = new ClassDataInterImpl2(allstudents);
        cdi.printAllStudentInfo();
        cdi.printAverageScore();
    }
}
