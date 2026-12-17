// 实验六：事件处理方法的设计  二、简单计算器事件处理方法的设计
// 功能：在实验五窗体基础上加入事件监听，选择加减乘除后点击"计算"得到结果
package inputface;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;

public class Easymath extends JFrame implements ActionListener {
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

        // 注册事件监听器
        B.addActionListener(this);
        t1.addActionListener(this);
        t2.addActionListener(this);

        for (int i = 0; i < 5; i++) {
            p[i] = new JPanel();
        }

        p[0].add(l1);
        p[0].add(t1);
        p[0].validate();

        for (int i = 0; i < r.length; i++) {
            r[i] = new JRadioButton(s[i]);
            r[i].addActionListener(this);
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

    @Override
    public void actionPerformed(ActionEvent e) {
        if (r[0].isSelected() == true && e.getSource() == B) {
            l3.setText("" + (new Double(t1.getText()) + new Double(t2.getText())));
        } else if (r[1].isSelected() == true && e.getSource() == B) {
            l3.setText("" + (new Double(t1.getText()) - new Double(t2.getText())));
        } else if (r[2].isSelected() == true && e.getSource() == B) {
            l3.setText("" + (new Double(t1.getText()) * new Double(t2.getText())));
        } else if (r[3].isSelected() == true && e.getSource() == B) {
            l3.setText("" + (new Double(t1.getText()) / new Double(t2.getText())));
        }
    }

    public static void main(String[] args) {
        new Easymath();
    }
}
