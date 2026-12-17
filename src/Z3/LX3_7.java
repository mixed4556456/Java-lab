// 实验三：异常处理  六、使用 finally 子句
// mathodA 抛异常后 finally 仍执行；mathodB 正常 return 前 finally 仍执行
public class LX3_7 {
    static void mathodA() {
        try {
            System.out.println("\nmathodA 抛出一个异常");
            throw new RuntimeException();
        } finally {
            System.out.println("执行 mathodA 的 finally");
        }
    }

    static void mathodB() {
        try {
            System.out.println("mathodB 正常返回");
            return;
        } finally {
            System.out.println("执行 mathodB 的 finally");
        }
    }

    public static void main(String args[]) {
        try {
            mathodA();
        } catch (Exception e) {
            mathodB();
        }
    }
}
