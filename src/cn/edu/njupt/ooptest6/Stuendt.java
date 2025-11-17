package cn.edu.njupt.ooptest6;

public class Stuendt {
    private String name;
    private int age;
    private double hight;
    private double weight;

    public void setName(String value) {
        this.name = value;
    }
    public String getName() {
        return name;
    }
    public void setAge(int num) {
        if (num > 0 && num <= 100) {
            age = num;
        }
        else
            System.out.println("年龄不合法");
    }
    public int getAge() {
        return age;
    }
    public void setHight(double num) {
        if (num > 0 && num <= 2.5) {
            hight = num;
        }
        else
            System.out.println("身高不合法");
    }
    public double getHight() {
        return hight;
    }
    public void setWeight(double num) {
        if (num > 0 && num <= 200) {
            weight = num;
        }
        else
            System.out.println("体重不合法");
    }
    public double getWeight() {
        return weight;
    }
    public void study() {
        System.out.println(name + "正在学习~");
    }
}
