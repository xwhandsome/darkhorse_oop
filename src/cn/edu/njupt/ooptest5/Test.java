package cn.edu.njupt.ooptest5;

public class Test {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.setName("小白");
        System.out.println(d1.getName());
        d1.setAge(2);
        System.out.println(d1.getAge());
        d1.eat();
    }
}
