package cn.edu.njupt.ooptest10;

public class Test {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("张三");
        s.setAge(18);
        System.out.println(s.getName());
        System.out.println(s.getAge());
        s.study();
        s.eat();
        s.sleep();

        Student ss = new Student("李四", 19);
        System.out.println(ss.getName());
        System.out.println(ss.getAge());
        ss.study();
        ss.eat();
        ss.sleep();
    }
}
