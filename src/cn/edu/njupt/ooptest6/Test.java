package cn.edu.njupt.ooptest6;

public class Test {
    public static void main(String[] args) {
        Stuendt s1 = new Stuendt();
        s1.setName("张三");
        s1.setAge(18);
        s1.setHight(1.7);
        s1.setWeight(80.5);

        // 大一
        System.out.println(s1.getName() + "," +s1.getAge() + "," +s1.getHight() + "," +s1.getWeight());
        s1.study();

        // 大二
        s1.setAge(s1.getAge()+1);
        double newWeight = s1.getWeight() + 10;
        s1.setWeight(newWeight);
        System.out.println(s1.getName() + "," +s1.getAge() + "," +s1.getHight() + "," +s1.getWeight());

        // 大三
        s1.setAge(s1.getAge()+1);
        double newWeight1 = s1.getWeight() - 2;
        s1.setWeight(newWeight1);
        double newHight = s1.getHight() + 0.02;
        s1.setHight(newHight);
        System.out.println(s1.getName() + "," +s1.getAge() + "," +s1.getHight() + "," +s1.getWeight());

        // 大四
        s1.setAge(s1.getAge()+1);
        System.out.println(s1.getName() + "," +s1.getAge() + "," +s1.getHight() + "," +s1.getWeight());

        s1.setAge(s1.getAge()+1);
        System.out.println(s1.getName() + "," +s1.getAge() + "," +s1.getHight() + "," +s1.getWeight());
    }
}
