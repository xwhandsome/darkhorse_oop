package cn.edu.njupt.nimingdemo2;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Test {
    public static void main(String[] args) {
        // 目标：搞清楚几个匿名接口的使用场景
        // 需求：创建一个登录窗口，窗口上只有一个登录按钮
        JFrame win = new JFrame("登录窗口");
        win.setSize(300, 200);
        win.setLocationRelativeTo(null);
        win.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        win.add(panel);

        JButton btn = new JButton("登录");
        win.add(btn);

        // java给按钮绑定事件侦听器对象
        // 匿名内部类，不是主动去用的，而是调用别人的功能的时候，别人让我们写一个匿名内部类，然后调用别人提供的功能
//        btn.addActionListener(new ActionListener() {
//            @Override
//            public void actionPerformed(ActionEvent e) {
//                System.out.println("登陆成功！");
//            }
//        });

        btn.addActionListener( e -> System.out.println("登陆成功！"));

        win.setVisible(true);
    }
}
