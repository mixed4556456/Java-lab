// 实验三：异常处理  四、使用 throw 语句抛出异常
// throwProcess 中抛出并捕获 NullPointerException 后再次抛出，由 main 再次捕获
public class LX3_4 {
    static void throwProcess() {
        try {
            throw new NullPointerException("空指针异常");
        } catch (NullPointerException e) {
            System.out.println("\n 在 throwProcess 方法中捕获一个 " + e.getMessage());
            throw e;
        }
    }

    public static void main(String args[]) {
        try {
            throwProcess();
        } catch (NullPointerException e) {
            System.out.println("再次捕获：" + e);
        }
    }
}
