package cn.edu.njupt.interface3;

public interface A {
    // 1.默认方法，用default修饰
    // 如何调用？使用接口的实现类对象调用
    public default void print() {
        System.out.println("===print方法===");
        print2();
    }

    // 2.私有方法
    // 接口中的其它实例方法调用
    private void print2() {
        System.out.println("===print2方法===");
    }

    // 3.静态方法
    // 只能用接口名调用
    static void print3() {
        System.out.println("===print3方法===");
    }
}
