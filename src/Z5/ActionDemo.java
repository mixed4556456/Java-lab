// 实验五：常用组件的使用方法  三、键盘鼠标响应实例的窗体的设计
// 功能：窗口下方显示鼠标左右键点击及坐标、键盘按键名称（本实验仅搭建窗体）
// 说明：事件监听（MouseListener/KeyListener）属于实验六内容，此处先建窗口
import javax.swing.*; // 载入 JFrame 所在的包

public class ActionDemo {
    JFrame f;
    JLabel result = new JLabel("");

    public ActionDemo() {
        f = new JFrame(); // 新建一窗口
        f.setSize(400, 300);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.add(result);
    }

    public static void main(String[] args) {
        new ActionDemo();
    }
}
