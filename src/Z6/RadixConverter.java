// 实验六：事件处理方法的设计  一、进制转换程序事件处理方法的设计
// 功能：在实验五进制转换窗体的基础上加入事件监听——输入 10 进制数
//       （回车或输入变化）后，文本区显示 2、8、16、10 进制的值（对应教材图 6.1）。
// 说明：教材此例只给出运行截图、未给出源码，本文件按图 6.1 的功能实现。
package inputface;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;

public class RadixConverter extends JFrame implements ActionListener {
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

        // 注册事件监听器：输入框回车、单选框切换都触发转换
        tInput.addActionListener(this);
        p[0].add(lInput);
        p[0].add(tInput);
        p[1].add(sp);
        p[2].add(lSelect);
        for (int i = 0; i < r.length; i++) {
            r[i] = new JRadioButton(s[i]);
            r[i].addActionListener(this);
            bg.add(r[i]);
            p[2].add(r[i]);
        }
        r[3].setSelected(true); // 默认选中 10 进制

        this.add(p[0], BorderLayout.NORTH);
        this.add(p[1], BorderLayout.CENTER);
        this.add(p[2], BorderLayout.SOUTH);
        update(); // 初始显示默认值 1000 的各进制结果
        tInput.setText("1000");
    }

    // 按当前输入值刷新文本区：与图 5.1 一致，同时显示四种进制的值
    private void update() {
        try {
            int n = Integer.parseInt(tInput.getText().trim());
            taResult.setText("2进制值为 " + Integer.toBinaryString(n) + "\n"
                    + "8进制值为 " + Integer.toOctalString(n) + "\n"
                    + "16进制值为 " + Integer.toHexString(n) + "\n"
                    + "10进制值为 " + n);
        } catch (NumberFormatException ex) {
            taResult.setText("请输入有效的 10 进制整数");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        update();
    }

    public static void main(String[] args) {
        new RadixConverter();
    }
}
