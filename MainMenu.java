/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

/**
 *
 * @author alifa
 */
import java.awt.*;
import javax.swing.*;

public class MainMenu extends JFrame {

    public MainMenu() {

        // Main window settings
        setTitle("Operating Systems Simulator");
        setSize(600, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Main title
        JLabel title = new JLabel(
                "Operating Systems Simulator",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(55, 55, 110));
        title.setBorder(
                BorderFactory.createEmptyBorder(25, 10, 20, 10)
        );
        add(title, BorderLayout.NORTH);

        // Buttons panel
        JPanel panel = new JPanel(new GridLayout(5, 1, 12, 15));
        panel.setBorder(
                BorderFactory.createEmptyBorder(15, 60, 35, 60)
        );
        panel.setBackground(Color.WHITE);

        // Create five buttons
        JButton btnFCFS = new JButton(
                "FCFS and SJF Non-Preemptive"
        );

        JButton btnSJF = new JButton(
                "SJF Preemptive and Round Robin"
        );

        JButton btnMemory = new JButton(
                "Memory Allocation"
        );

        JButton btnPage = new JButton(
                "Page Replacement"
        );

        JButton btnExit = new JButton("Exit");

        // Change button appearance
        JButton[] buttons = {
            btnFCFS, btnSJF, btnMemory, btnPage, btnExit
        };

        for (JButton button : buttons) {
            button.setFont(new Font("Arial", Font.BOLD, 16));
            button.setBackground(new Color(220, 220, 250));
            button.setForeground(Color.BLACK);
            button.setFocusPainted(false);
        }

        // Add buttons to panel
        panel.add(btnFCFS);
        panel.add(btnSJF);
        panel.add(btnMemory);
        panel.add(btnPage);
        panel.add(btnExit);

        add(panel, BorderLayout.CENTER);

        // Member 1: FCFS and SJF Non-Preemptive
        btnFCFS.addActionListener(e -> {
            new CPUSchedulingFCFSSJF().setVisible(true);
        });

        // Member 2: SJF Preemptive and Round Robin
        btnSJF.addActionListener(e -> {
            new CPUSchedulingGUI().setVisible(true);
        });

        // Member 3: Memory Allocation
        btnMemory.addActionListener(e -> {
            new MemoryAllocationGUI().setVisible(true);
        });

        // Member 4: Page Replacement
        btnPage.addActionListener(e -> {
            new PageReplacement().setVisible(true);
        });

        btnExit.addActionListener(e -> {
            System.exit(0);
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainMenu().setVisible(true);
        });
    }
}
