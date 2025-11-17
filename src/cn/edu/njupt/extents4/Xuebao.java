package cn.edu.njupt.extents4;

public class Xuebao extends Cry{

    private String name;
    private int age;
    private String sex;
    private String home;

    // 方法重写
    // 声明不变，重新实现
    @Override // 方法重写的校验注解，要求方法名称和形参与被重写方法一致
    public void cry() {
        System.out.println("芝士雪豹~");
    }

    public Xuebao() {
    }

    public Xuebao(String name, int age, String sex, String home) {
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.home = home;
    }

    // 调用兄弟构造器
    public Xuebao(String name, int age, String sex) {
        // 必须写在构造器的第一行
        this(name, age, sex, "理塘");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getHome() {
        return home;
    }

    public void setHome(String home) {
        this.home = home;
    }
}
