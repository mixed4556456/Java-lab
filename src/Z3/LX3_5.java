// 实验三：异常处理  五、使用 throws 子句  2．只是在方法中抛出异常的程序
// 打开可能不存在的文件 a3.txt，IOException 交由系统处理
import java.io.*;

public class LX3_5 {
    public static void main(String args[]) throws IOException {
        FileInputStream fis = new FileInputStream("a3.txt");
    }
}
