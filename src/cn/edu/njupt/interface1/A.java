package cn.edu.njupt.interface1;

public interface A {
    // 只能定义常量和抽象方法
    // 接口中定义常量可以省略public static final
    String SCHOOL_NAME = "NJUPT";
    // public static final String SCHOOL_NAME2 = "NJUPT";

    // 抽象方法
    public abstract void run();
    void run2();
}
