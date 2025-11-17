package cn.edu.njupt.ooptest1;

public class Test {
    public static void main(String[] args) {
        // 创建对象，记录第一只小狗的信息
        // 格式
        // 类名 对象名 = new 类名();

        Dog d1 = new Dog();

        d1.name = "小白";
        d1.age = 2;
        d1.weight = 5.0;
        d1.color = "白色";

        System.out.println("第一只小狗的信息：");
        System.out.println("名字：" + d1.name);
        System.out.println("年龄：" + d1.age);
        System.out.println("体重：" + d1.weight);
        System.out.println("毛发颜色：" + d1.color);

        Dog d2 = new Dog();
        d2.name = "小黑";
        d2.age = 1;
        d2.weight = 3.0;
        d2.color = "黑色";

        System.out.println("第二只小狗的信息：");
        System.out.println("名字：" + d2.name);
        System.out.println("年龄：" + d2.age);
        System.out.println("体重：" + d2.weight);
        System.out.println("毛发颜色：" + d2.color);

    }
}
