// 实验六：事件处理方法的设计  三、键盘鼠标响应
// 功能：鼠标左右键单击时显示点击的键与坐标；键盘按键时显示按键字符
import java.awt.event.*; // 载入 MouseListener 类所在的包
import javax.swing.*;    // 载入 JFrame 所在的包

public class ActionDemo implements MouseListener, KeyListener {
    JFrame f;
    JLabel result = new JLabel("");

    public ActionDemo() {
        f = new JFrame(); // 新建一窗口
        f.setSize(400, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(result);
        f.addMouseListener(this); // 为窗口增加鼠标事件监听器
        f.addKeyListener(this);
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public void mouseClicked(MouseEvent e) {
        result.setText("点击坐标为 (" + e.getX() + ", " + e.getY() + ")");
    }

    public void keyTyped(KeyEvent e) {
        // TODO: 在这添加你的代码
    }

    public void keyPressed(KeyEvent e) {
        // TODO: 在这添加你的代码
        String resultTemp = "键盘敲进去的字符为：" + e.getKeyChar() + "";
        result.setText(resultTemp);
    }

    public void keyReleased(KeyEvent e) {
        // TODO: 在这添加你的代码
    }

    public static void main(String[] args) {
        new ActionDemo();
    }
}
