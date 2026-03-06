import java.util.Scanner;

/**
 * DO NOT MODIFY THIS FILE (Locked Stub Code)
 * 
 * This stub validates that Band and Orchestra correctly implement
 * the MusicGroup interface and tests all required functionality.
 */
public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Validates that Band and Orchestra implement MusicGroup
        MusicGroup band = new Band();
        MusicGroup orchestra = new Orchestra();

        // Read ages for band members (9 members)
        int[] bandAges = new int[9];
        for (int i = 0; i < 9; i++) {
            bandAges[i] = scanner.nextInt();
        }

        // Read ages for orchestra members (9 members)
        int[] orchestraAges = new int[9];
        for (int i = 0; i < 9; i++) {
            orchestraAges[i] = scanner.nextInt();
        }

        // Calculate and print average ages
        band.calculateAvgAge(bandAges);
        orchestra.calculateAvgAge(orchestraAges);

        // Remove 2 band members
        int bandRemoveId1 = scanner.nextInt();
        band.removeMember(bandRemoveId1);
        int bandRemoveId2 = scanner.nextInt();
        band.removeMember(bandRemoveId2);

        // Remove 3 orchestra members (tests the "already removed" case)
        int orchRemoveId1 = scanner.nextInt();
        orchestra.removeMember(orchRemoveId1);
        int orchRemoveId2 = scanner.nextInt();
        orchestra.removeMember(orchRemoveId2);
        int orchRemoveId3 = scanner.nextInt();
        orchestra.removeMember(orchRemoveId3);

        // Transfer orchestra members (only Orchestra has this method)
        Orchestra orch = (Orchestra) orchestra;
        int numTransfers = scanner.nextInt();
        for (int i = 0; i < numTransfers; i++) {
            int fee = scanner.nextInt();
            int id = scanner.nextInt();
            orch.transferMember(fee, id);
        }

        scanner.close();
    }
}
