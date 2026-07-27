
import java.util.Scanner;

public class FCFS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of processes : ");
        int n = sc.nextInt();

        int[] arrival = new int[n];
        int[] burst = new int[n];
        int[] completion = new int[n];
        int[] waiting = new int[n];
        int[] turnaround = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter the arrival time of P" + (i + 1) + " : ");
            arrival[i] = sc.nextInt();

            System.out.print("Enter the burst time of P" + (i + 1) + " : ");
            burst[i] = sc.nextInt();
        }

        // calculation of completion time

        completion[0] = arrival[0] + burst[0];
        for (int i = 1; i < n; i++) {
            completion[i] = Math.max(completion[i - 1], arrival[i]) + burst[i];
        }

        // calculation of tat , wt

        for (int i = 0; i < n; i++) {
            turnaround[i] = completion[i] - arrival[i];
            waiting[i] = turnaround[i] - waiting[i];
        }

        // output

        System.out.println("\nProcess\t\tAT\t\tBT\t\tCT\t\tTAT\t\tWT");

        for (int i = 0; i < n; i++) {
            System.out.println("P" + (i + 1) + "\t\t"
                    + arrival[i] + "\t\t"
                    + burst[i] + "\t\t"
                    + completion[i] + "\t\t"
                    + turnaround[i] + "\t\t"
                    + waiting[i]);
        }

    }
}
