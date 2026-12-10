/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;
public class SchedulingLogic {
    




    // Store the scheduling results
    public static class Result {
        public int[] waiting;
        public int[] turnaround;
        public double avgWaiting;
        public double avgTurnaround;

        public ArrayList<String> gantt = new ArrayList<>();
        public ArrayList<Integer> times = new ArrayList<>();
    }

    private static void addStep(Result r, String name, int time) {
        if (r.gantt.isEmpty()
                || !r.gantt.get(r.gantt.size() - 1).equals(name)) {
            r.gantt.add(name);
            r.times.add(time);
        }
    }

    private static void calculate(Result r, int[] arrival,
            int[] burst, int[] completion) {

        int n = arrival.length;

        r.waiting = new int[n];
        r.turnaround = new int[n];

        for (int i = 0; i < n; i++) {
            r.turnaround[i] = completion[i] - arrival[i];
            r.waiting[i] = r.turnaround[i] - burst[i];

            r.avgWaiting += r.waiting[i];
            r.avgTurnaround += r.turnaround[i];
        }

        r.avgWaiting /= n;
        r.avgTurnaround /= n;
    }

    // SJF Preemptive
    public static Result sjf(int[] arrival, int[] burst) {

        int n = arrival.length;
        int[] remaining = burst.clone();
        int[] completion = new int[n];

        Result r = new Result();

        int time = 0;
        int finished = 0;

        while (finished < n) {

            int shortest = -1;

            for (int i = 0; i < n; i++) {
                if (arrival[i] <= time && remaining[i] > 0) {
                    if (shortest == -1
                            || remaining[i] < remaining[shortest]) {
                        shortest = i;
                    }
                }
            }

            if (shortest == -1) {
                addStep(r, "Idle", time);
                time++;
                continue;
            }

            addStep(r, "P" + (shortest + 1), time);

            remaining[shortest]--;
            time++;

            if (remaining[shortest] == 0) {
                completion[shortest] = time;
                finished++;
            }
        }

        r.times.add(time);
        calculate(r, arrival, burst, completion);

        return r;
    }

    public static Result roundRobin(int[] arrival,
            int[] burst, int quantum) {

        int n = arrival.length;
        int[] remaining = burst.clone();
        int[] completion = new int[n];

        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            if (arrival[a] != arrival[b]) {
                return Integer.compare(arrival[a], arrival[b]);
            }
            return Integer.compare(a, b);
        });

        Queue<Integer> ready = new LinkedList<>();
        Result r = new Result();

        int time = 0;
        int finished = 0;
        int next = 0;

        while (finished < n) {

            // Add processes that arrived
            while (next < n && arrival[order[next]] <= time) {
                ready.add(order[next]);
                next++;
            }

            if (ready.isEmpty()) {
                addStep(r, "Idle", time);
                time = arrival[order[next]];
                continue;
            }

            int p = ready.remove();

            addStep(r, "P" + (p + 1), time);

            int runTime = Math.min(quantum, remaining[p]);

            remaining[p] -= runTime;
            time += runTime;
            while (next < n && arrival[order[next]] <= time) {
                ready.add(order[next]);
                next++;
            }

            if (remaining[p] == 0) {
                completion[p] = time;
                finished++;
            } else {
                ready.add(p);
            }
        }

        r.times.add(time);
        calculate(r, arrival, burst, completion);

        return r;
    }
}
