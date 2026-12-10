/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
/**
 *
 * @author alifa
 */
public class RoundRobin {
public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of processes.");
            return;
        }

        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] remaining = new int[n];
        int[] completion = new int[n];
        int[] waiting = new int[n];
        int[] turnaround = new int[n];

        // Enter arrival and burst times
        for (int i = 0; i < n; i++) {
            System.out.println("Process P" + (i + 1));

            System.out.print("Arrival time: ");
            arrival[i] = input.nextInt();

            System.out.print("Burst time: ");
            burst[i] = input.nextInt();

            if (arrival[i] < 0 || burst[i] <= 0) {
                System.out.println("Invalid process information.");
                return;
            }

            remaining[i] = burst[i];
        }

        System.out.print("Enter time quantum: ");
        int quantum = input.nextInt();

        if (quantum <= 0) {
            System.out.println("Quantum must be positive.");
            return;
        }

        int time = 0;
        int finished = 0;

        Queue<Integer> ready = new LinkedList<>();
        boolean[] added = new boolean[n];

        ArrayList<String> gantt = new ArrayList<>();
        ArrayList<Integer> ganttTimes = new ArrayList<>();

        while (finished < n) {
            for (int i = 0; i < n; i++) {
                if (!added[i] && arrival[i] <= time) {
                    ready.add(i);
                    added[i] = true;
                }
            }
            if (ready.isEmpty()) {
                if (gantt.isEmpty() ||
                        !gantt.get(gantt.size() - 1).equals("Idle")) {
                    gantt.add("Idle");
                    ganttTimes.add(time);
                }
                time++;
                continue;
            }

            int p = ready.remove();

            String processName = "P" + (p + 1);

            if (gantt.isEmpty() ||
                    !gantt.get(gantt.size() - 1).equals(processName)) {
                gantt.add(processName);
                ganttTimes.add(time);
            }

            int runTime = Math.min(quantum, remaining[p]);

            remaining[p] -= runTime;
            time += runTime;

            for (int i = 0; i < n; i++) {
                if (!added[i] && arrival[i] <= time) {
                    ready.add(i);
                    added[i] = true;
                }
            }

            if (remaining[p] == 0) {
                completion[p] = time;
                finished++;
            } else {
                ready.add(p);
            }
        }
        ganttTimes.add(time);

        double totalWaiting = 0;
        double totalTurnaround = 0;

        System.out.println("\nRound Robin Results");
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
