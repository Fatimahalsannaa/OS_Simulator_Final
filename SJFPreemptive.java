/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.util.Scanner;
import java.util.ArrayList;


public class SJFPreemptive {
     public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Number of processes must be positive.");
            return;
        }

        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] remaining = new int[n];
        int[] completion = new int[n];
        int[] waiting = new int[n];
        int[] turnaround = new int[n];

        // Enter process information
        for (int i = 0; i < n; i++) {
            System.out.println("Process P" + (i + 1));

            System.out.print("Arrival time: ");
            arrival[i] = input.nextInt();

            System.out.print("Burst time: ");
            burst[i] = input.nextInt();

            if (arrival[i] < 0 || burst[i] <= 0) {
                System.out.println("Invalid arrival or burst time.");
                return;
            }

            remaining[i] = burst[i];
        }

        int time = 0;
        int finished = 0;

        ArrayList<String> gantt = new ArrayList<>();
        ArrayList<Integer> ganttTimes = new ArrayList<>();

        // SJF Preemptive scheduling
        while (finished < n) {

            int shortest = -1;

            for (int i = 0; i < n; i++) {

                if (arrival[i] <= time && remaining[i] > 0) {

                    if (shortest == -1 ||
                            remaining[i] < remaining[shortest]) {
                        shortest = i;
                    }
                }
            }

            String processName;

            if (shortest == -1) {
                processName = "Idle";
            } else {
                processName = "P" + (shortest + 1);
            }

            // Record only when the running process changes
            if (gantt.isEmpty() ||
                    !gantt.get(gantt.size() - 1).equals(processName)) {
                gantt.add(processName);
                ganttTimes.add(time);
            }

            if (shortest == -1) {
                time++;
                continue;
            }

            remaining[shortest]--;
            time++;

            if (remaining[shortest] == 0) {
                completion[shortest] = time;
                finished++;
            }
        }

        ganttTimes.add(time);

        double totalWaiting = 0;
        double totalTurnaround = 0;

        System.out.println("\nSJF Preemptive Results");
        System.out.println("Process\tArrival\tBurst\tWaiting\tTurnaround");

        for (int i = 0; i < n; i++) {

            turnaround[i] = completion[i] - arrival[i];
            waiting[i] = turnaround[i] - burst[i];

            totalWaiting += waiting[i];
            totalTurnaround += turnaround[i];

            System.out.println("P" + (i + 1) + "\t"
                    + arrival[i] + "\t"
                    + burst[i] + "\t"
                    + waiting[i] + "\t"
                    + turnaround[i]);
        }

        System.out.printf("\nAverage Waiting Time: %.2f%n",
                totalWaiting / n);

        System.out.printf("Average Turnaround Time: %.2f%n",
                totalTurnaround / n);

        // Display Gantt chart
        System.out.println("\nGantt Chart:");

        for (String process : gantt) {
            System.out.print("| " + process + " ");
        }
        System.out.println("|");

        for (int t : ganttTimes) {
        System.out.print(t + "\t");
        }
        System.out.println();
    }
}

   

   

 

