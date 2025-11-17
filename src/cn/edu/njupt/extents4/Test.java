package cn.edu.njupt.extents4;

public class Test {
    public static void main(String[] args) {
        Xuebao xuebao = new Xuebao("雪豹1号", 3, "雄性", "甘孜");
        System.out.println(xuebao.getName());
        System.out.println(xuebao.getAge());
        System.out.println(xuebao.getSex());
        System.out.println(xuebao.getHome());
        xuebao.cry();

        System.out.println("_______________________________________");

        Xuebao xuebao2 = new Xuebao("雪豹2号", 5, "雄性");
        System.out.println(xuebao2.getName());
        System.out.println(xuebao2.getAge());
        System.out.println(xuebao2.getSex());
        System.out.println(xuebao2.getHome());
        xuebao.cry();
    }
}
