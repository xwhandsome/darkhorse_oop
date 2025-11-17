package cn.edu.njupt.oopdemo1;

public class Card {
    private String carID;
    private String name;
    private String phone;
    private double money;

    public String getCarID() {
        return carID;
    }

    public Card() {
    }

    public Card(String carID, String name, String phone, double money) {
        this.carID = carID;
        this.name = name;
        this.phone = phone;
        this.money = money;
    }

    public void setCarID(String carID) {
        this.carID = carID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    // 存金额
    public void saveMoney(double money) {
        this.money += money;
    }

    // 消费金额
    public void consumeMoney(double money) {
        this.money -= money;
    }
}
