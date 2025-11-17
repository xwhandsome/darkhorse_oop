package cn.edu.njupt.ooptest9;

public class Student {
    private String name;
    private int age;
    private String gender;
    private int hight;

    // 构造方法
    // 空参构造方法
    public Student() {
    }

    // 带全部参数的构造方法
    public Student(String name, int age, String gender, int hight) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.hight = hight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setHight(int hight) {
        this.hight = hight;
    }

    public int getHight() {
        return hight;
    }
}
