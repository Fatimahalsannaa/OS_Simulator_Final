/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;


public class CPUSchedulingFCFSSJF extends JFrame implements ActionListener {

    static class Proc {
        int id, arrival, burst;
        int start, completion, waiting, turnaround;
        Proc(int id, int arrival, int burst) {
            this.id = id; this.arrival = arrival; this.burst = burst;
        }
    }

    // One block of the Gantt chart (pid = 0 means CPU idle)
    static class Segment {
        int pid, start, end;
        Segment(int pid, int start, int end) {
            this.pid = pid; this.start = start; this.end = end;
        }
    }

    // ---------- GUI components ----------
    JTextField countInput = new JTextField("4", 4);
    JButton setBtn = new JButton("Set Processes");
    JComboBox<String> algoBox = new JComboBox<>(new String[]{
        "FCFS", "SJF (Non-Preemptive)", "Compare Both"});
    JButton runBtn = new JButton("Run");
    JButton clearBtn = new JButton("Clear");

    DefaultTableModel inputModel = new DefaultTableModel(
        new String[]{"Process", "Arrival Time", "Burst Time"}, 0) {
        public boolean isCellEditable(int r, int c) { return c != 0; }
    };
    JTable inputTable = new JTable(inputModel);
    JTabbedPane resultTabs = new JTabbedPane();

    public CPUSchedulingFCFSSJF() {
        setTitle("CPU Scheduling - FCFS & SJF (Non-Preemptive)");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top: choose number of processes + algorithm
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Number of processes:"));
        top.add(countInput);
        top.add(setBtn);
        top.add(new JLabel("   Algorithm:"));
        top.add(algoBox);
        top.add(runBtn);
        top.add(clearBtn);
        setBtn.addActionListener(this);
        runBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        // Left: input table
        JScrollPane inputScroll = new JScrollPane(inputTable);
        inputScroll.setBorder(BorderFactory.createTitledBorder(
            "Enter Arrival Time and Burst Time"));
        inputScroll.setPreferredSize(new Dimension(300, 0));

        add(top, BorderLayout.NORTH);
        add(inputScroll, BorderLayout.WEST);
        add(resultTabs, BorderLayout.CENTER);

        fillInputRows(4);
    }

    // ---------- Event handling ----------
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == setBtn) {
            try {
                int n = Integer.parseInt(countInput.getText().trim());
                if (n <= 0 || n > 50) throw new NumberFormatException();
                fillInputRows(n);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid number of processes (1 - 50).");
            }
        } else if (e.getSource() == clearBtn) {
            resultTabs.removeAll();
            fillInputRows(inputModel.getRowCount());
        } else if (e.getSource() == runBtn) {
            runSelected();
        }
    }

    void fillInputRows(int n) {
        if (inputTable.isEditing()) inputTable.getCellEditor().stopCellEditing();
        inputModel.setRowCount(0);
        for (int i = 1; i <= n; i++)
            inputModel.addRow(new Object[]{"P" + i, "", ""});
        resultTabs.removeAll();
    }

    // Read the table; returns null if input is invalid
    List<Proc> readProcesses() {
        if (inputTable.isEditing()) inputTable.getCellEditor().stopCellEditing();
        List<Proc> list = new ArrayList<>();
        try {
            for (int i = 0; i < inputModel.getRowCount(); i++) {
                int at = Integer.parseInt(inputModel.getValueAt(i, 1).toString().trim());
                int bt = Integer.parseInt(inputModel.getValueAt(i, 2).toString().trim());
                if (at < 0 || bt <= 0) throw new NumberFormatException();
                list.add(new Proc(i + 1, at, bt));
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Invalid input! Arrival time must be 0 or more, and burst time must be greater than 0.");
            return null;
        }
        return list;
    }

    void runSelected() {
        List<Proc> base = readProcesses();
        if (base == null) return;
        resultTabs.removeAll();
        String choice = (String) algoBox.getSelectedItem();

        if (choice.equals("FCFS") || choice.equals("Compare Both"))
            addResultTab("FCFS", base, true);
        if (choice.startsWith("SJF") || choice.equals("Compare Both"))
            addResultTab("SJF (Non-Preemptive)", base, false);
    }

    // ---------- Build one result tab ----------
    void addResultTab(String name, List<Proc> base, boolean fcfs) {
        // Work on a fresh copy so the two algorithms do not affect each other
        List<Proc> procs = new ArrayList<>();
        for (Proc p : base) procs.add(new Proc(p.id, p.arrival, p.burst));

        List<Segment> gantt = fcfs ? runFCFS(procs) : runSJF(procs);

        // Results table
        DefaultTableModel m = new DefaultTableModel(new String[]{
            "Process", "Arrival", "Burst", "Start", "Completion",
            "Waiting Time", "Turnaround Time"}, 0);
        double totalWT = 0, totalTAT = 0;
        for (Proc p : procs) {
            m.addRow(new Object[]{"P" + p.id, p.arrival, p.burst, p.start,
                p.completion, p.waiting, p.turnaround});
            totalWT += p.waiting;
            totalTAT += p.turnaround;
        }
        double avgWT = totalWT / procs.size();
        double avgTAT = totalTAT / procs.size();

        JTable table = new JTable(m);
        table.setEnabled(false);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setPreferredSize(new Dimension(600, 160));

        JLabel avg = new JLabel(String.format(
            "  Average Waiting Time = %.2f        Average Turnaround Time = %.2f",
            avgWT, avgTAT));
        avg.setFont(avg.getFont().deriveFont(Font.BOLD, 14f));
        avg.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        JPanel north = new JPanel(new BorderLayout());
        north.add(tableScroll, BorderLayout.CENTER);
        north.add(avg, BorderLayout.SOUTH);

        GanttPanel chart = new GanttPanel(gantt);
        JScrollPane chartScroll = new JScrollPane(chart,
            ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER,
            ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        chartScroll.setBorder(BorderFactory.createTitledBorder("Gantt Chart"));
        chartScroll.setPreferredSize(new Dimension(600, 150));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(north, BorderLayout.CENTER);
        panel.add(chartScroll, BorderLayout.SOUTH);
        resultTabs.addTab(name, panel);
    }

    // ---------- Algorithms ----------

    // FCFS: run processes in order of arrival time
    static List<Segment> runFCFS(List<Proc> procs) {
        List<Proc> order = new ArrayList<>(procs);
        order.sort(Comparator.comparingInt((Proc p) -> p.arrival)
                             .thenComparingInt(p -> p.id));
        List<Segment> gantt = new ArrayList<>();
        int time = 0;
        for (Proc p : order) {
            if (time < p.arrival) {                 // CPU idle until process arrives
                gantt.add(new Segment(0, time, p.arrival));
                time = p.arrival;
            }
            finish(p, time);
            gantt.add(new Segment(p.id, p.start, p.completion));
            time = p.completion;
        }
        return gantt;
    }

    // SJF Non-Preemptive: among arrived processes pick the shortest burst
    static List<Segment> runSJF(List<Proc> procs) {
        List<Proc> remaining = new ArrayList<>(procs);
        List<Segment> gantt = new ArrayList<>();
        int time = 0;
        while (!remaining.isEmpty()) {
            Proc next = null;
            for (Proc p : remaining) {
                if (p.arrival <= time) {
                    if (next == null || p.burst < next.burst
                        || (p.burst == next.burst && p.arrival < next.arrival)
                        || (p.burst == next.burst && p.arrival == next.arrival && p.id < next.id))
                        next = p;
                }
            }
            if (next == null) {                      // nobody has arrived: CPU idle
                int nextArrival = Integer.MAX_VALUE;
                for (Proc p : remaining) nextArrival = Math.min(nextArrival, p.arrival);
                gantt.add(new Segment(0, time, nextArrival));
                time = nextArrival;
                continue;
            }
            finish(next, time);
            gantt.add(new Segment(next.id, next.start, next.completion));
            time = next.completion;
            remaining.remove(next);
        }
        return gantt;
    }

    // Fill start / completion / turnaround / waiting for a process
    static void finish(Proc p, int startTime) {
        p.start = startTime;
        p.completion = startTime + p.burst;
        p.turnaround = p.completion - p.arrival;   // TAT = CT - AT
        p.waiting = p.turnaround - p.burst;        // WT  = TAT - BT
    }

    // ---------- Gantt chart drawing ----------
    static class GanttPanel extends JPanel {
        List<Segment> segs;
        static final int UNIT = 36, LEFT = 20, TOP = 25, H = 50;
        static final Color[] COLORS = {
            new Color(0x7FB3D5), new Color(0x82E0AA), new Color(0xF8C471),
            new Color(0xC39BD3), new Color(0xF1948A), new Color(0x76D7C4),
            new Color(0xF7DC6F), new Color(0xAED6F1)};

        GanttPanel(List<Segment> segs) {
            this.segs = segs;
            int total = segs.get(segs.size() - 1).end;
            setPreferredSize(new Dimension(LEFT * 2 + total * UNIT, 110));
            setBackground(Color.WHITE);
        }

        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            FontMetrics fm = g2.getFontMetrics();
            for (Segment s : segs) {
                int x = LEFT + s.start * UNIT;
                int w = (s.end - s.start) * UNIT;
                g2.setColor(s.pid == 0 ? Color.LIGHT_GRAY
                                       : COLORS[(s.pid - 1) % COLORS.length]);
                g2.fillRect(x, TOP, w, H);
                g2.setColor(Color.BLACK);
                g2.drawRect(x, TOP, w, H);
                String label = s.pid == 0 ? "Idle" : "P" + s.pid;
                g2.drawString(label, x + (w - fm.stringWidth(label)) / 2, TOP + H / 2 + 5);
                g2.drawString(String.valueOf(s.start), x - fm.stringWidth(String.valueOf(s.start)) / 2,
                    TOP + H + 18);
            }
            int last = segs.get(segs.size() - 1).end;
            g2.drawString(String.valueOf(last),
                LEFT + last * UNIT - fm.stringWidth(String.valueOf(last)) / 2, TOP + H + 18);
        }
    }

    // ---------- Main ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CPUSchedulingFCFSSJF().setVisible(true));
    }
}
