package cn.edu.njupt.nimingdemo1;

public class Test {
    public static void main(String[] args) {

        // 匿名内部类
        // 匿名内部类本质是一个子类，继承了Animal类，重写cry方法
        Animal a = new Animal(){
            @Override
            public void cry() {
                System.out.println("🐱是喵喵喵的叫~");
            }
        };
        a.cry();
    }
}
