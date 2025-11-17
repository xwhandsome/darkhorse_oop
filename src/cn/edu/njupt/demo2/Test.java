package cn.edu.njupt.demo2;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        // 目标：面向对象编程实现智能家具控制系统
        // 角色：设备（吊灯，电视机，洗衣机，落地窗）
        // 具备功能：开、关
        // 谁控制他们：智能控制系统（单例）
        // 1.定义设备类，创建设备对象代表家里的设备
        // 2.准备这些设备对象，放到一个数组中
        JD[] jds = new JD[4];
        jds[0] = new TV("小米电视", true);
        jds[1] = new WashMachin("美的洗衣机", true);
        jds[2] = new Lamp("欧莱雅灯泡", true);
        jds[3] = new Air("美的空调", true);

        // 3.为设备对象创建一个开关功能，定义一个接口，实现开关动能
        // 4.创建智能控制系统对象，控制设备开关
        SmartControl sc = SmartControl.getInstance();
        // 5.控制电视机
        // sc.control(jds[0]);

        // 6.提示用户操作 a. 展示全部设备信息 b. 选择设备 c. 开关设备
        // 打印设备信息
        while (true) {
            sc.printAllJDInfo(jds);
            System.out.println("请选择设备：");
            Scanner scanner = new Scanner(System.in);
            String command = scanner.next();
            switch (command) {
                case "1":
                    sc.control(jds[0]);
                    break;
                case "2":
                    sc.control(jds[1]);
                    break;
                case "3":
                    sc.control(jds[2]);
                    break;
                case "4":
                    sc.control(jds[3]);
                    break;
                case "q":
                    System.out.println("退出系统！");
                    return;
                default:
                    System.out.println("输入错误！");
                    break;
            }
        }
    }
}
