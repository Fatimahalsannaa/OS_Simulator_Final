Operating Systems Simulator

 1. Project Overview

This project is an Operating Systems Simulator developed using Java for the Principles of Operating Systems course at Prince Mohammad bin Fahd University (PMU).

The project helps students understand how operating system algorithms work. It includes CPU Scheduling, Memory Allocation, and Page Replacement. Users can enter data, run algorithms, and view the results through graphical user interfaces (GUIs).

 2. Tools Used

- Java: Used to write the program.
- Apache NetBeans:Used to develop and run the project.
- Java Swing: Used to create the GUIs.
- GitHub:Used to store and share the project files.

 3. Project Features

CPU Scheduling

The project includes four algorithms:

- First Come First Served (FCFS)
- SJF Non-Preemptive
- SJF Preemptive
- Round Robin (RR)

The program calculates waiting time, turnaround time, and their averages. It also shows the results and Gantt charts.

Memory Allocation

The project includes three algorithms:

- First Fit
- Best Fit
- Worst Fit

Users enter memory block sizes and process sizes. The program shows which memory block is assigned to each process. If a process cannot be allocated, the program displays "Not Allocated."

Page Replacement

The project includes three algorithms:

- FIFO
- Optimal
- LRU

Users enter the number of frames and the page reference string. The program shows page faults, page hits, hit ratio, miss ratio, and the contents of the memory frames.

 4. How to Run the Project

1. Download the project from GitHub.
2. Open Apache NetBeans IDE.
3. Select File → Open Project.
4. Choose the `OS_Simulator` project folder.
5. Make sure the Java Development Kit (JDK) is installed.
6. Open the GUI file you want to run.
7. Right-click the file and select Run File.

The GUI files are:

- `CPUSchedulingFCFSSJF.java` — FCFS and SJF Non-Preemptive.
- `CPUSchedulingGUI.java` — SJF Preemptive and Round Robin.
- `MemoryAllocationGUI.java` — First Fit, Best Fit, and Worst Fit.
- `PageReplacement.java` — FIFO, Optimal, and LRU.

5. Sample Inputs and Outputs

CPU Scheduling

Example Input:

- Number of processes: 3
- Arrival Times: 0, 1, 2
- Burst Times: 8, 4, 2
- Time Quantum: 2 (for Round Robin)

Output:

The program displays the waiting time and turnaround time for each process. It also calculates the average times and shows a Gantt chart.

Memory Allocation

Example Input:

- Memory Block Sizes: 200, 700, 400, 300, 600
- Process Sizes: 313, 550, 120, 426
- Algorithm: First Fit

Example Output:

- P1 (313) → Block B2
- P2 (550) → Block B5
- P3 (120) → Block B1
- P4 (426) → Not Allocated

Page Replacement

Example Input:

- Number of Frames: 3
- Page Reference String: 7, 0, 1, 2, 0, 3, 0, 4

Output:

The program runs FIFO, Optimal, and LRU. It displays the page faults, page hits, hit ratio, miss ratio, and changes in memory frames.
 4. How to Run the Project

1. Download the project from GitHub.
2. Open Apache NetBeans IDE.
3. Select **File → Open Project**.
4. Open the `OS_Simulator` project folder.
5. Make sure the Java Development Kit (JDK) is installed.
6. Open `MainMenu.java`.
7. Right-click the file and select Run File.
 Main Menu

The project includes a Main Menu that connects all the algorithms in one application.

Users can select one of the following options:

- FCFS and SJF Non-Preemptive: Opens the first CPU Scheduling GUI.
- SJF Preemptive and Round Robin: Opens the second CPU Scheduling GUI.
- Memory Allocation: Opens the First Fit, Best Fit, and Worst Fit simulator.
- Page Replacement: Opens the FIFO, Optimal, and LRU simulator.
- Exit: Closes the application.

Each option opens its own GUI, where users can enter data, run algorithms, and view the results.
 6. Input Validation

The program checks user inputs to avoid errors.

- Memory block sizes and process sizes must be greater than zero.
- The number of frames must be greater than zero.
- Page numbers cannot be negative.
- Incorrect inputs display an error message.

 7. Team Responsibilities

This project was developed by four team members.

-  Raghad Alyami 202301643:FCFS and SJF Non-Preemptive.
- Fatimah  Alsannaa 202201952:SJF Preemptive and Round Robin.
- Maria Almohishi 202201885:First Fit, Best Fit, and Worst Fit.
- Lana Bahamdan 202301472: FIFO, Optimal, and LRU.

All members contributed to the development and testing of the project.

 8. Conclusion

The Operating Systems Simulator helps students understand important operating system algorithms. It provides a simple way to test different inputs, compare results, and learn how CPU Scheduling, Memory Allocation, and Page Replacement work.
