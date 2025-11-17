package cn.edu.njupt.extents2;

public class Test {
    public static void main(String[] args) {
        Fu fu = new Fu();
        // fu.privateMethod();  当前包的其他方法不能访问
        fu.defaultMethod();
        fu.protectedMethod();
        fu.publicMethod();
    }
}
