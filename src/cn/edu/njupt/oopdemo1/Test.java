package cn.edu.njupt.oopdemo1;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        // 加油站支付小程序

        GoldCard goldCard = new GoldCard("川A66666", "丁真", "18888888888", 5000);
        SilverCard silverCard = new SilverCard("渝A66666", "王源", "16666666666", 2000);
        pay(goldCard);

    }

    // 支付机
    public static void pay(Card card) {
        System.out.println("请刷卡，请输入当前消费金额：");
        Scanner sc = new Scanner(System.in);
        double m = sc.nextDouble();
        card.consumeMoney(m);
    }
}
