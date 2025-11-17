package cn.edu.njupt.singleinstance;
// 设计成单例模式
public class A {
    // 2.创建一个静态的成员变量，保存对象
    // public static final A a = new A();
    private static A a = new A();

    // 1.私有化构造器，确保不能创造过多的对象
    private A() {
    }

    // 3.创建一个静态方法，返回对象
    public static A getInstance() {
        return a;
    }
}
