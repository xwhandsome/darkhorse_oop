package cn.edu.njupt.ooptest4;

public class  Test {
    public static void main(String[] args) {
        Teacher t = new Teacher();
        t.name = "张三";
        t.age = 18;

        // 获取老师的信息并打印在控制台上
        System.out.println("老师姓名：" + t.name);
        System.out.println("老师年龄：" + t.age);

        // 调用老师中的方法
        t.teach();
        t.eat();
        t.sleep();
    }
}
