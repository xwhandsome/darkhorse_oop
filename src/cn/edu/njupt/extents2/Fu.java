package cn.edu.njupt.extents2;

public class Fu {


    // 只能当前类访问
    private void privateMethod() {
        System.out.println("private方法");
    }

    // 当前类和同一个包下的其他访问
    void defaultMethod() {
        System.out.println("默认方法");
    }

    // 当前类、同一个包下的其他类、子类可以访问
    protected void protectedMethod() {
        System.out.println("protected方法");
    }

    // 任何类都可以访问
    public void publicMethod() {
        System.out.println("public方法");
    }

    public static void main(String[] args) {
        Fu fu = new Fu();
        fu.privateMethod();
        fu.defaultMethod();
        fu.protectedMethod();
        fu.publicMethod();
    }
}
