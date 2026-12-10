/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package os_simulator;

/**
 *
 * @author alifa
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class ContiguousMemoryAllocation {

   
  public static int[] firstFit(int[] blocks, int[] processes) {

    int[] remaining = blocks.clone();
    int[] allocation = new int[processes.length];

    for (int i = 0; i < allocation.length; i++) {
        allocation[i] = -1;
    }

    for (int i = 0; i < processes.length; i++) {

        for (int j = 0; j < remaining.length; j++) {

            if (remaining[j] >= processes[i]) {

                allocation[i] = j;

                remaining[j] -= processes[i];

                break;
            }
        }
    }

    return allocation;  
   }
  
    public static int[] bestFit(int[] blocks, int[] processes) {

        int[] remaining = blocks.clone();

        int[] allocation = new int[processes.length];

       
        for (int i = 0; i < allocation.length; i++) {
            allocation[i] = -1;
        }

      
        for (int i = 0; i < processes.length; i++) {

            int bestIndex = -1;

         
            for (int j = 0; j < remaining.length; j++) {

            if (remaining[j] >= processes[i]) {

              if (bestIndex == -1 ||
            remaining[j] < remaining[bestIndex]) {

            bestIndex = j;
                    }
                }
            }
            if (bestIndex != -1) {

                allocation[i] = bestIndex;

                remaining[bestIndex] -= processes[i];
            }
        }

        return allocation;
    }

public static int[] worstFit(int[] blocks, int[] processes) {

    int[] remaining = blocks.clone();
    int[] allocation = new int[processes.length];

    for (int i = 0; i < allocation.length; i++) {
        allocation[i] = -1;
    }

    for (int i = 0; i < processes.length; i++) {

        int worstIndex = -1;

        for (int j = 0; j < remaining.length; j++) {

            if (remaining[j] >= processes[i]) {

                if (worstIndex == -1 ||
                    remaining[j] > remaining[worstIndex]) {

                    worstIndex = j;
                }
            }
        }

        if (worstIndex != -1) {
            allocation[i] = worstIndex;
            remaining[worstIndex] -= processes[i];
        }
    }

    return allocation;
}


 public static void main(String[] args) {

        int[] blocks = {200, 700, 400, 300, 600};
        int[] processes = {313, 550, 120, 426};

        // FIRST FIT
 int[] result = firstFit(blocks, processes);

 System.out.println("FIRST FIT RESULTS");
 System.out.println("---------------------------");

for (int i = 0; i < processes.length; i++) {
if (result[i] == -1) {
System.out.println("P" + (i + 1) + " - Not Allocated");
} else {
System.out.println("P" + (i + 1) + " - Block B" + (result[i] + 1));
}
}
 // BEST FIT
 int[] bestResult = bestFit(blocks, processes);

 System.out.println("\nBEST FIT RESULTS");
 System.out.println("---------------------------");

  for (int i = 0; i < processes.length; i++) {
  if (bestResult[i] == -1) {
 System.out.println("P" + (i + 1) + " - Not Allocated");
  } else {
 System.out.println("P" + (i + 1) + " - Block B" + (bestResult[i] + 1));
  }
  }
        
      
// WORST FIT
int[] worstResult = worstFit(blocks, processes);

System.out.println("\nWORST FIT RESULTS");
System.out.println("---------------------------");

for (int i = 0; i < processes.length; i++) {

    if (worstResult[i] == -1) {
        System.out.println("P" + (i + 1) + " - Not Allocated");
    } else {
        System.out.println("P" + (i + 1) + " - Block B" + (worstResult[i] + 1));
    }
}

    }
 
}