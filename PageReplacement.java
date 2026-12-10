/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PageReplacement extends JFrame implements ActionListener {
JTextField frameInput = new JTextField(5);
JTextField pageInput = new JTextField(30);
JButton run = new JButton("Run All Algorithms");
JTable 	resultsTable = new JTable();
JTabbedPane tabs = new JTabbedPane();

public PageReplacement() {
setTitle("Page Replacement Algorithms");
setSize(950, 650);
setDefaultCloseOperation(DISPOSE_ON_CLOSE);
setLocationRelativeTo(null);
JPanel input = new JPanel();
input.add(new JLabel("Number of frames:"));
input.add(frameInput);
input.add(new JLabel("Page Reference String:"));
input.add(pageInput);
input.add(run);
run.addActionListener(this);
add(input, BorderLayout.NORTH);
JPanel results = new JPanel(new BorderLayout());
JScrollPane summaryScroll = new JScrollPane(resultsTable);
summaryScroll.setPreferredSize(new Dimension(900, 100));
results.add(summaryScroll, BorderLayout.NORTH);
results.add(tabs, BorderLayout.CENTER);
add(results, BorderLayout.CENTER);
}

public void actionPerformed(ActionEvent e) {
int framesNum;
int[] pages;
try {
framesNum = Integer.parseInt(frameInput.getText().trim());
if (framesNum <= 0) throw new NumberFormatException();
String[] pageNum = pageInput.getText().trim().split("[,\\s]+", -1);
pages = new int[pageNum.length];
for (int i = 0; i < pageNum.length; i++) {
pages[i] = Integer.parseInt(pageNum[i]);
if (pages[i] < 0) throw new NumberFormatException();
}
} catch (NumberFormatException error) {
JOptionPane.showMessageDialog(this,"Invalid input! Frames must be greater than 0 and page numbers must be 0 or greater.");
return;
}
DefaultTableModel result = table(new String[]{"Algorithm", "Page Faults", "Hits", "Hit Ratio", "Miss Ratio"});
tabs.removeAll();
       
for (String name : new String[]{"FIFO", "Optimal", "LRU"}) {
DefaultTableModel steps = stepsTable(framesNum);
int faults;
if (name.equals("FIFO")) faults = fifo(framesNum, pages, steps);
else if (name.equals("Optimal")) faults = optimal(framesNum, pages, steps);
else faults = lru(framesNum, pages, steps);
int hits = pages.length - faults;
result.addRow(new Object[]{name, faults, hits,
String.format("%.2f%%", 100.0 * hits / pages.length),
String.format("%.2f%%", 100.0 * faults / pages.length)});
JTable t = new JTable(steps);
t.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
tabs.addTab(name, new JScrollPane(t));
}
resultsTable.setModel(result);
}

static DefaultTableModel table(String[] columns) {
return new DefaultTableModel(columns, 0) {
public boolean isCellEditable(int row, int column) { return false; }
};
}

static DefaultTableModel stepsTable(int framesNum) {
String[] columns = new String[framesNum + 3];
columns[0] = "Step";
columns[1] = "Page";
for (int i = 0; i < framesNum; i++) columns[i + 2] = "Frame " + (i + 1);
columns[framesNum + 2] = "Result";
return table(columns);
}

static void showStep(DefaultTableModel model, int i, int page, int[] frames, boolean fault) {
Object[] row = new Object[frames.length + 3];
row[0] = i + 1;
row[1] = page;
for (int j = 0; j < frames.length; j++)
row[j + 2] = frames[j] == -1 ? "-" : frames[j];
row[frames.length + 2] = fault ? "Page Fault" : "Page Hit";
model.addRow(row);
}

static int findPage(int[] frames, int page) {
for (int i = 0; i < frames.length; i++)
if (frames[i] == page) return i;
return -1;
}

static int[] emptyFrames(int framesNum) {
int[] frames = new int[framesNum];
for (int i = 0; i < framesNum; i++) {
frames[i] = -1;
}
return frames;
}


static int fifo(int framesNum, int[] pages, DefaultTableModel model) {
int[] frames = emptyFrames(framesNum);
int next = 0, faults = 0;
for (int i = 0; i < pages.length; i++) {
boolean fault = findPage(frames, pages[i]) == -1;
if (fault) {
frames[next] = pages[i];
next = (next + 1) % framesNum;
faults++;
}
showStep(model, i, pages[i], frames, fault);
}
return faults;
}

   
static int optimal(int framesNum, int[] pages, DefaultTableModel model) {
int[] frames = emptyFrames(framesNum);
int faults = 0;
for (int i = 0; i < pages.length; i++) {
boolean fault = findPage(frames, pages[i]) == -1;
if (fault) {
int position = findPage(frames, -1);
if (position == -1) {
int farthest = -1;
for (int frameIndex = 0; frameIndex < framesNum; frameIndex++) {
int j = i + 1;
while (j < pages.length && pages[j] != frames[frameIndex]) j++;
if (j > farthest) {
farthest = j;
position= frameIndex;
}
}
}
frames[position] = pages[i];
faults++;
}
showStep(model, i, pages[i], frames, fault);
}
return faults;
}

static int lru(int framesNum, int[] pages, DefaultTableModel model) {
int[] frames = emptyFrames(framesNum);
int[] lastUsed = new int[framesNum];
int faults = 0;
for (int i = 0; i < pages.length; i++) {
int position = findPage(frames, pages[i]);
boolean fault = position == -1;
if (fault) {
position = findPage(frames, -1);
if (position == -1) {
position = 0;
for (int frameIndex = 1; frameIndex< framesNum; frameIndex++)
if (lastUsed[frameIndex] < lastUsed[position]) position = frameIndex;
}
frames[position] = pages[i];
faults++;
}
lastUsed[position] = i;
showStep(model, i, pages[i], frames, fault);
}
return faults;
}

public static void main(String[] args) {
new PageReplacement().setVisible(true);
}


}