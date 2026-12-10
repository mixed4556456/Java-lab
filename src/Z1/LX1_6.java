package Z1;

public class LX1_6 {
    public static void main(String args[]) {
        int k, i = 3, j = 4;
        k = i + j;
        System.out.println("在复合块外的输出k=" + k);
        {
            float f;
            f = j + 4.5F;
            i++;
            System.out.println("在复合块内的输出f=" + f);
            System.out.println("在复合块内的输出k=" + k);
        }
        System.out.println("在复合块外的输出i=" + i);
    }
}
