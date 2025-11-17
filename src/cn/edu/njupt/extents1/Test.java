package cn.edu.njupt.extents1;

public class Test {
    public static void main(String[] args) {
        // 创建对象
        // 子类可以继承父类的非私有成员
        // 子类对象是由父类和子类多张设计图共同创建的对象
        Teacher t = new Teacher();
        t.setName("张三");
        t.setSex("男");
        t.setSkill("java");
        System.out.println(t.getName());
        System.out.println(t.getSex());
        System.out.println(t.getSkill());
    }
}
