
import java.awt.*;
import java.util.*;
import javax.swing.JFrame;

public class Clock extends JFrame implements Runnable {

    Thread clockThread;

    public void start() {
        if (clockThread == null) {
            clockThread = new Thread(this, "Clock");
            clockThread.start();
        }
    }

    @ Override
    public void run() {
        while (clockThread != null) {
            repaint();
            try {
                clockThread.sleep(1000);
            } catch (InterruptedException e) {
            }
        }
    }

    @ Override
    public void paint(Graphics g) {
        Date now = new Date();
        g.drawString(now.getHours() + ";" + now.getMinutes() + ";" + now.getSeconds(),5,10);
}
public void stop() {
        clockThread.stop();
        clockThread = null;
    }
}
