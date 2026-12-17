// 实验三：异常处理  五、使用 throws 子句  3．带有捕获处理的 throws 子句
// mathod 用 throws 抛出异常，main 中捕获处理
import java.io.*;

public class LX3_6 {
    static void mathod() throws IllegalAccessException {
        System.out.println("\n 在 mathod 中抛出一个异常");
        throw new IllegalAccessException();
    }

    public static void main(String args[]) {
        try {
            mathod();
        } catch (IllegalAccessException e) {
            System.out.println("在 main 中捕获异常：" + e);
        }
    }
}
