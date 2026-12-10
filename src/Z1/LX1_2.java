package Z1;

public class LX1_2 {
    static int i = 10;
    static int k = 100;

    public static void main(String args[]) {
        {
            System.out.println("i=" + i);
            System.out.println("k=" + k);
        }
        System.out.println("i=" + i);
        System.out.println("k=" + k); // 编译时将出错，k变量的使用范围已超出作用域
    }
}
