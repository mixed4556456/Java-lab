// 实验五：常用组件的使用方法  一、进制转换窗体的设计
// 功能：在窗口中创建单选框、文本区域、单行文本框等组件，
//       根据用户输入的 10 进制数，可转换为 2、8、16 进制数（对应教材图 5.1）。
// 说明：教材此例只给出运行截图、未给出源码，本文件按图 5.1 的界面搭建；
//       事件处理（输入、选择单选框后的转换）属于实验六，见 src/Z6/RadixConverter.java。
package inputface;

import javax.swing.*;
import java.awt.*;

public class RadixConverter extends JFrame {
    JPanel p[] = new JPanel[4];
    JLabel lInput, lSelect;
    JTextField tInput;
    JTextArea taResult;
    JScrollPane sp;
    String s[] = { "2进制", "8进制", "16进制", "10进制" };
    JRadioButton r[] = new JRadioButton[s.length];
    ButtonGroup bg = new ButtonGroup();

    public RadixConverter() {
        this.setTitle("进制转换");
        this.setSize(400, 320);
        setLocation(440, 120);
        this.setVisible(true);
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lInput = new JLabel("输入 10 进制数");
        tInput = new JTextField(12);
        taResult = new JTextArea(6, 30);
        taResult.setEditable(false);
        sp = new JScrollPane(taResult);
        lSelect = new JLabel("请选择进制：");

        for (int i = 0; i < 4; i++) {
            p[i] = new JPanel();
        }

        p[0].add(lInput);
        p[0].add(tInput);
        p[1].add(sp);
        p[2].add(lSelect);
        for (int i = 0; i < r.length; i++) {
            r[i] = new JRadioButton(s[i]);
            bg.add(r[i]);
            p[2].add(r[i]);
        }
        r[3].setSelected(true); // 默认选中 10 进制，与图 5.1 一致

        this.add(p[0], BorderLayout.NORTH);
        this.add(p[1], BorderLayout.CENTER);
        this.add(p[2], BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new RadixConverter();
    }
}
