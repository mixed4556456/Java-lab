// 实验三：异常处理  3．包含多个 catch 子句的异常处理程序
// 运行不输入参数 -> 被 0 除异常；输入 22 -> 数组下标越界异常
public class LX3_3 {
    public static void main(String[] args) {
        try {
            int a = args.length;
            System.out.println("\na = " + a);
            int b = 42 / a;
            int c[] = { 1 };
            c[42] = 99;
        } catch (ArithmeticException e) {
            System.out.println("发生了被 0 除：" + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("数组下标越界：" + e);
        }
    }
}
