import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KLHReportCard extends JFrame implements ActionListener {

    JLabel title, nameLbl, rollLbl, marksLbl;
    JTextField nameTxt, rollTxt, oopTxt, aimlTxt, psTxt, cnTxt;
    JButton calcBtn, clearBtn, printBtn;
    JTextArea output;
    JScrollPane scrollPane;

    public KLHReportCard() {

        setTitle("KLH Student Report Card");
        setSize(700, 720);  // Slightly reduced height
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Center the frame on the screen
        setLocationRelativeTo(null);

        Color primaryRed = new Color(178, 34, 34);
        Color whiteColor = Color.WHITE;
        Color blackColor = Color.BLACK;

        getContentPane().setBackground(primaryRed);

        Font titleFont = new Font("Georgia", Font.BOLD, 28);
        Font labelFont = new Font("Arial", Font.BOLD, 18);

        // Title in Black
        title = new JLabel("🏫 KLH Student Report Card", SwingConstants.CENTER);
        title.setBounds(120, 20, 450, 40);
        title.setForeground(blackColor);
        title.setFont(titleFont);
        add(title);

        // Labels
        nameLbl = createLabel("Student Name:", 70, blackColor);
        rollLbl = createLabel("Roll Number:", 110, blackColor);
        marksLbl = createLabel("Enter Marks (out of 50):", 150, blackColor);

        nameTxt = createTextField(70);
        rollTxt = createTextField(110);

        oopTxt = createSubjectInput("OOP", 200, blackColor);
        aimlTxt = createSubjectInput("AIML", 240, blackColor);
        psTxt = createSubjectInput("P & S", 280, blackColor);
        cnTxt = createSubjectInput("CN", 320, blackColor);

        // Buttons
        calcBtn = new JButton("Calculate");
        calcBtn.setBounds(80, 370, 150, 40);
        styleButton(calcBtn);
        calcBtn.addActionListener(this);
        add(calcBtn);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(260, 370, 150, 40);
        styleButton(clearBtn);
        clearBtn.addActionListener(this);
        add(clearBtn);

        printBtn = new JButton("Print");
        printBtn.setBounds(440, 370, 150, 40);
        styleButton(printBtn);
        printBtn.addActionListener(e -> printReport());
        add(printBtn);

        // Output Text Area
        output = new JTextArea();
        output.setFont(new Font("Monospaced", Font.BOLD, 16));
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        scrollPane = new JScrollPane(output);
        scrollPane.setBounds(50, 430, 600, 200); // Slightly smaller height
        add(scrollPane);

        setVisible(true);
    }

    private JLabel createLabel(String text, int y, Color color) {
        JLabel lbl = new JLabel(text);
        lbl.setBounds(50, y, 250, 30);
        lbl.setForeground(color);
        lbl.setFont(new Font("Arial", Font.BOLD, 18));
        add(lbl);
        return lbl;
    }

    private JTextField createTextField(int y) {
        JTextField txt = new JTextField();
        txt.setBounds(260, y, 250, 30);
        add(txt);
        return txt;
    }

    private JTextField createSubjectInput(String subject, int y, Color color) {
        JLabel lbl = new JLabel(subject + ":");
        lbl.setBounds(50, y, 200, 30);
        lbl.setForeground(color);
        lbl.setFont(new Font("Arial", Font.BOLD, 18));
        add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(260, y, 200, 30);
        add(txt);

        return txt;
    }

    private void styleButton(JButton btn) {
        btn.setBackground(Color.WHITE);
        btn.setForeground(new Color(178, 34, 34));
        btn.setFont(new Font("Arial", Font.BOLD, 16));
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == clearBtn) {
            nameTxt.setText("");
            rollTxt.setText("");
            oopTxt.setText("");
            aimlTxt.setText("");
            psTxt.setText("");
            cnTxt.setText("");
            output.setText("");
            return;
        }

        try {
            String name = nameTxt.getText();
            String roll = rollTxt.getText();

            if (name.isEmpty() || roll.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill Student Details!");
                return;
            }

            int oop = Integer.parseInt(oopTxt.getText());
            int aiml = Integer.parseInt(aimlTxt.getText());
            int ps = Integer.parseInt(psTxt.getText());
            int cn = Integer.parseInt(cnTxt.getText());

            if (oop > 50 || aiml > 50 || ps > 50 || cn > 50 ||
                oop < 0 || aiml < 0 || ps < 0 || cn < 0) {
                JOptionPane.showMessageDialog(this, "Marks must be 0 - 50!");
                return;
            }

            int total = oop + aiml + ps + cn;
            double percentage = (total / 200.0) * 100;
            double cgpa = percentage / 10;
            double sgpa = cgpa;

            String grade = getGrade(percentage);

            output.setText(
                    "🏫 KLH Student Report Card\n\n" +
                    "Name          : " + name + "\n" +
                    "Roll Number   : " + roll + "\n\n" +
                    "Total Marks   : " + total + " / 200\n" +
                    "Percentage    : " + String.format("%.2f", percentage) + "%\n" +
                    "Grade         : " + grade + "\n" +
                    "SGPA          : " + String.format("%.2f", sgpa) + "\n" +
                    "CGPA          : " + String.format("%.2f", cgpa) + "\n\n" +
                    "--------------------------------------------\n" +
                    " ✅ Result Generated Successfully!\n"
            );

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter Valid Numeric Marks!");
        }
    }

    private String getGrade(double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B+";
        if (percentage >= 60) return "B";
        if (percentage >= 50) return "C";
        return "F";
    }

    private void printReport() {
        try {
            boolean complete = output.print();
            if (complete) {
                JOptionPane.showMessageDialog(this, "Printed Successfully ✅");
            } else {
                JOptionPane.showMessageDialog(this, "Printing Cancelled ❌");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Printing ❌: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new KLHReportCard();
    }
}
