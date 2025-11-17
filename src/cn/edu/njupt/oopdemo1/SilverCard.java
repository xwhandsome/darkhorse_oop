package cn.edu.njupt.oopdemo1;

public class SilverCard extends Card{

    public SilverCard(String carID, String name, String phone, double money) {
        super(carID, name, phone, money);
    }
    @Override
    public void consumeMoney(double money) {
        System.out.println("您当前使用银卡消费：" + money);
        System.out.println("优惠后的价格：" + money * 0.9);
        if(getMoney() < money * 0.8){
            System.out.println("账户余额不足，请充值！");
            return;
        }
        setMoney(getMoney() - money * 0.9);
    }
}
