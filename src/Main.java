import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;

public class Main extends JFrame {

    public Main() {

        // config
        setLayout(new GridLayout(3, 1));

        // increasing numbers panel
        Blackboard increasing = new Blackboard();
        ValuePanel increasingNums = new ValuePanel(increasing, Color.blue);
        add(increasingNums);
        Thread thread1 = new Thread(new DataSource(increasing, "increasing"));
        thread1.setDaemon(true);

        // decreasing numbers panel
        Blackboard decreasing = new Blackboard();
        ValuePanel decreasingNums = new ValuePanel(decreasing, Color.green);
        add(decreasingNums);
        Thread thread2 = new Thread(new DataSource(decreasing, "decreasing"));
        thread2.setDaemon(true);

        // randomized numbers panel
        Blackboard randomized = new Blackboard();
        ValuePanel randomizedNums = new ValuePanel(randomized, Color.yellow);
        add(randomizedNums);
        Thread thread3 = new Thread(new DataSource(randomized, "random"));
        thread3.setDaemon(true);

        // start threads
        thread1.start();
        thread2.start();
        thread3.start();
    }

    public static void main(String[] args) {
        Main frame = new Main();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Lab 9 By Megan Fung");
        frame.setSize(400, 250);
        frame.setVisible(true);
    }

}