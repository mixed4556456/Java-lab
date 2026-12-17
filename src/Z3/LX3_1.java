// 实验三：异常处理  一、使用 try…catch 语句处理异常
// 1．异常类型匹配的处理方式：主动产生 ArithmeticException 并捕获
public class LX3_1 {
    public static void main(String[] arg3) {
        System.out.println("这是一个异常处理的例子\n");
        try {
            int i = 10;
            i /= 0;
        } catch (ArithmeticException e) {
            System.out.println("异常是：" + e.getMessage());
        } finally {
            System.out.println("finally 语句被执行");
        }
    }
}
