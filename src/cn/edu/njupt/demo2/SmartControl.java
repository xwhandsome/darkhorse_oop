package cn.edu.njupt.demo2;

public class SmartControl {

    // 单例
    private static final SmartControl smartControl = new SmartControl();
    private SmartControl(){}
    public static SmartControl getInstance() {
        return smartControl;
    }

    // 多态
    public void control(JD jd) {
        System.out.println("开始您的操作。。。");
        System.out.println(jd.getName() + "状态目前是:" + (jd.isOn() ? "开" : "关"));
        jd.press();
        System.out.println(jd.getName() + "状态已经是:" + (jd.isOn() ? "开" : "关"));
    }

    public void printAllJDInfo(JD[] jds) {
        // 打印设备信息
        for (int i = 0; i < jds.length; i++) {
            JD jd = jds[i];
            System.out.println((i+1) + "," + jd.getName() + "状态目前是:" + (jd.isOn() ? "开" : "关"));
        }
    }
}
