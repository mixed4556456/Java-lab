// 实验五：常用组件的使用方法  二、简单计算器窗体的设计
// 功能：输入操作数 1 和操作数 2，选择加减乘除中的一种运算，点击"计算"得到结果
// 说明：本实验只做界面搭建；教材原稿中 r[i].addActionListener(this) 属实验六
//       的事件处理内容，且此时 this 尚未实现 ActionListener，故此处移除。
package inputface;

import javax.swing.*;
import java.awt.*;

public class Easymath extends JFrame {
    JPanel p[] = new JPanel[5];
    JLabel l1, l2, l3;
    JTextField t1, t2;
    JButton B;
    String s[] = { "+", "-", "*", "/" };
    JRadioButton r[] = new JRadioButton[s.length];
    ButtonGroup bg = new ButtonGroup();

    public Easymath() {
        this.setTitle("简单计算器");
        this.setSize(250, 250);
        setLocation(440, 150);
        this.setVisible(true);
        this.setResizable(false);
        l1 = new JLabel("操作数 1");
        l2 = new JLabel("操作数 2");
        l3 = new JLabel();
        B = new JButton("计算");
        t1 = new JTextField(10);
        t2 = new JTextField(10);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        for (int i = 0; i < 5; i++) {
            p[i] = new JPanel();
        }

        p[0].add(l1);
        p[0].add(t1);
        p[0].validate();

        for (int i = 0; i < r.length; i++) {
            r[i] = new JRadioButton(s[i]);
            bg.add(r[i]);
            p[1].add(r[i]);
        }

        p[2].add(l2);
        p[2].add(t2);
        p[3].add(B);
        p[3].add(l3);
        p[4].add(p[1]);
        p[4].add(p[2]);
        this.add(p[0], BorderLayout.NORTH);
        this.add(p[4], BorderLayout.CENTER);
        this.add(p[3], BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new Easymath();
    }
}
