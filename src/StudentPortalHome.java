import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentPortalHome extends JFrame {

    public StudentPortalHome() {
        setTitle("STI ROSARIO - Student Portal");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

     
        Color stiYellow = new Color(255, 204, 0);  
        Color stiBlue = new Color(0, 51, 102);    
        Color lightBlue = new Color(204, 229, 255);

    
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(stiYellow);

        JLabel schoolLabel = new JLabel("STI ROSARIO", JLabel.CENTER);
        schoolLabel.setFont(new Font("Arial", Font.BOLD, 32));
        schoolLabel.setForeground(stiBlue);

        JPanel termPanel = new JPanel(new FlowLayout());
        termPanel.setBackground(stiYellow);

        JLabel yearLabel = new JLabel("School Year:");
        yearLabel.setForeground(stiBlue);
        JComboBox<String> yearBox = new JComboBox<>(new String[]{"2025-2026"});

        JLabel termLabel = new JLabel("Term:");
        termLabel.setForeground(stiBlue);
        JComboBox<String> termBox = new JComboBox<>(new String[]{"1st Term"});

        termPanel.add(yearLabel);
        termPanel.add(yearBox);
        termPanel.add(termLabel);
        termPanel.add(termBox);

        headerPanel.add(schoolLabel);
        headerPanel.add(termPanel);
        add(headerPanel, BorderLayout.NORTH);

    
        String[] columns = {"Subject", "Grade", "Remarks"};
        Object[][] data = {
            {"Object Oriented Programming", "", ""},
            {"Platform Technology", "", ""},
            {"Human Computer Interaction", "", ""}
        };
        JTable gradeTable = new JTable(new DefaultTableModel(data, columns));
        gradeTable.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gradeTable.setRowHeight(25);
        gradeTable.setBackground(lightBlue);
        gradeTable.setGridColor(stiBlue);
        gradeTable.setSelectionBackground(stiBlue);
        gradeTable.setSelectionForeground(stiYellow);

        JScrollPane tableScroll = new JScrollPane(gradeTable);
        add(tableScroll, BorderLayout.CENTER);

 
        JPanel footerPanel = new JPanel(new BorderLayout());
        footerPanel.setBackground(stiYellow);

        JButton computeBtn = new JButton("Compute");
        computeBtn.setBackground(stiBlue);
        computeBtn.setForeground(stiYellow);
        computeBtn.setFont(new Font("Arial", Font.BOLD, 16));
        computeBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Grades computed!");
        });

        JLabel footerNote = new JLabel("© 2025 STI College Rosario", JLabel.CENTER);
        footerNote.setForeground(stiBlue);
        footerNote.setFont(new Font("SansSerif", Font.PLAIN, 12));

        footerPanel.add(computeBtn, BorderLayout.CENTER);
        footerPanel.add(footerNote, BorderLayout.SOUTH);

        add(footerPanel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentPortalHome().setVisible(true));
    }
}