package Z2;

class StaticDemo {
    static int x;
    static int y;

    public static int getX() {
        return x;
    }

    public static void setX(int newX) {
        x = newX;
    }

    public static int getY() {
        return y;
    }

    public static void setY(int newY) {
        y = newY;
    }
}

public class LX2_4 {
    public void main(String[] args) {
        System.out.println("静态变量x=" + StaticDemo.getX());
        // 无法从静态上下文中引用非静态 变量y
        System.out.println("实例变量y=" + StaticDemo.getY());
        StaticDemo a = new StaticDemo();
        StaticDemo b = new StaticDemo();
        a.setX(1);
        a.setY(2);
        b.setX(3);
        b.setY(4);
        System.out.println("静态变量a.x=" + a.getX());
        System.out.println("实例变量a.y=" + a.getY());
        System.out.println("静态变量b.x=" + b.getX());
        System.out.println("实例变量b.y=" + b.getY());
    }
}
