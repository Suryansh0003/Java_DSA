package java_job_ready;
import java.awt.*;

public class student extends Frame {

    student() {

        // Background Color
        setBackground(new Color(230, 240, 255));

        // Heading
        Label heading = new Label("STUDENT INFORMATION", Label.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 18));
        heading.setForeground(Color.BLUE);

        // Labels
        Label l1 = new Label("Name     : Suryansh Chourasiya");
        Label l2 = new Label("Roll No  : YOUR_ROLL_NO");
        Label l3 = new Label("Course   : MCA");

        Font f = new Font("Arial", Font.PLAIN, 15);
        l1.setFont(f);
        l2.setFont(f);
        l3.setFont(f);

        // Position
        heading.setBounds(40, 40, 320, 40);
        l1.setBounds(70, 100, 250, 30);
        l2.setBounds(70, 140, 250, 30);
        l3.setBounds(70, 180, 250, 30);

        // Add Labels
        add(heading);
        add(l1);
        add(l2);
        add(l3);

        // Frame Settings
        setTitle("Student Details");
        setSize(400, 300);
        setLayout(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new student();
    }
}