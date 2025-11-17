package cn.edu.njupt.polymorphism1;

public class Test {
    public static void main(String[] args) {
        // 认识多态，对象多态，行为多态
        // 继承关系+方法重写
        // 变量没有多态
        Animal a1 = new Wolf();
        a1.run();  // 方法：编译看左边，运行看右边
        Animal a2 = new Wugui();
        a2.run();
    }
}
