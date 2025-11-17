package cn.edu.njupt.oopdemo1;

public class GoldCard extends Card{

    public GoldCard(String carID, String name, String phone, double money) {
        super(carID, name, phone, money);
    }
    @Override
    public void consumeMoney(double money) {
        System.out.println("您当前使用金卡消费：" + money);
        System.out.println("优惠后的价格：" + money * 0.8);
        if(getMoney() < money * 0.8){
            System.out.println("账户余额不足，请充值！");
            return;
        }
        // 更新账户余额
        setMoney(getMoney() - money * 0.8);
        // 判断是否大于200，打印洗车票
        if (money * 0.8 >= 200) {
            printTicket();
        }
        else {
            System.out.println("您当前消费不满200，不能免费洗车！");
        }
    }

    public void printTicket(){
        System.out.println("您已获得洗车券");
    }
}
