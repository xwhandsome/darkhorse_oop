package cn.edu.njupt.ooptest2;

public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "张三";
        s1.gender = "男";
        s1.age = 18;
        s1.height = 1.7;

        System.out.println("姓名：" + s1.name);
        System.out.println("性别：" + s1.gender);
        System.out.println("年龄：" + s1.age);
        System.out.println("身高：" + s1.height);
    }
}
