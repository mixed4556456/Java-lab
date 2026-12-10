
public class Ch81 extends Thread {

    int n;

    Ch81() {
        Thread td = new Thread(this);
        td.start();
    }

    @ Override
    public void run() {
        for (n = 0; n < 6; n++) {
            try {
                System.out.print(n);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Exception");
            }
        }
    }

    public static void main(String args[]) {
        new Ch81();
    }
}
