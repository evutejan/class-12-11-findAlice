import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] names = {"Luna", "Mike", "Robin", "Alice", "Emilis", "Eva", "Jonas", "Mary", "Justina", "Martynas", "Sigitas", "Daiva"};
        int[][] grades = {
                {4, 7, 3, 6},
                {2, 2, 2, 2},
                {6, 7, 4, 2},
                {6, 7, 7, 5},
                {6, 7, 7, 7},
                {3, 4, 2, 7},
                {3, 6, 6, 7},
                {7, 1, 5, 6},
                {7, 1, 5, 7},
                {2, 1, 5, 7},
                {2, 1, 5, 3},
                {2, 1, 5, 7},
        };

        for (int i = 0; i < 10; i++) {
            System.out.println(names[i]);
        }
        boolean isFound = false;
        for (int i = 0; i < 12; i++) {
            if (names[i] == "Alice") {
                System.out.println(names[i]);
                isFound = true;
                break; }

        }
        if (!isFound) System.out.println("Student not found. Please dont cry :)");

        int temp[] = new int[12];
        for (int i = 0; i < grades.length; i++) {
            int sum = 0;
            for (int j = 0; j < grades[i].length; j++) {
                sum += grades[i][j];
            }
            int avg = sum / grades[i].length;
            System.out.println(names[i] + " " + avg);
            temp[i] = avg;
        }
        for (int k = 0; k < 3; k++) {
            int max = -1;
            int index = -1;
            for (int i = 0; i < temp.length; i++) {
                if (temp[i] > max) {
                    max = temp[i];
                    index = i;
                }
                else continue;
            }
            System.out.println("Number " + (k + 1) + ": " + names[index] + " " + temp[index]);
            temp[index] = -1;
        }
        //Arrays.sort(temp);
        //System.out.println(temp[temp.length-1] + " " + temp[temp.length-2] + " " + temp[temp.length-3]);

        }
    }

