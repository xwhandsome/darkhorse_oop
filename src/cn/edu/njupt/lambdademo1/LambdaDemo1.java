package cn.edu.njupt.lambdademo1;

public class LambdaDemo1 {
    public static void main(String[] args) {
        Animal a1 = new Animal() {
            @Override
            public void cry() {
                System.out.println("叫");
            }
        };
        a1.cry();

//        Swim s = new Swim() {
//            @Override
//            public void swimming() {
//                System.out.println("游泳");
//            }
//        };
//        s.swimming();

        Swim s = () -> {
            System.out.println("游泳");
        };
        s.swimming();

    }
}

abstract class Animal {
    public abstract void cry();
}

// 函数式接口：只有一个抽象方法
@FunctionalInterface
interface Swim{
    void swimming();
}
