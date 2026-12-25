import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.print("How many numbers do you want to enter? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            int num = sc.nextInt();
            numbers.add(num);
        }

        System.out.println("\n----- RESULTS -----");

        System.out.printf("%-20s %s%n", "Numbers entered:", numbers);
        System.out.printf("%-20s %d%n", "Sum:", findSum(numbers));
        System.out.printf("%-20s %.2f%n", "Average:", findAverage(numbers));

if (!numbers.isEmpty()) {
        System.out.printf("%-20s %d%n", "Largest:", findLargest(numbers));
        System.out.printf("%-20s %d%n", "Smallest:", findSmallest(numbers));
} else {
        System.out.printf("%-20s %s%n", "Largest:", "Not available");
        System.out.printf("%-20s %s%n", "Smallest:", "Not available");
}

        System.out.printf("%-20s %s%n", "Sorted values:", sortNumbers(numbers));

        sc.close();
    }
    public static int findSum(ArrayList<Integer> numbers) {
    int sum = 0;

    for (int num : numbers) {
        sum = sum + num;
    }

    return sum;
}
public static double findAverage(ArrayList<Integer> numbers) {
    if (numbers.isEmpty()) {
        return 0;
    }

    int sum = findSum(numbers);
    return (double) sum / numbers.size();
}
public static int findLargest(ArrayList<Integer> numbers) {
    int largest = numbers.get(0);

    for (int num : numbers) {
        if (num > largest) {
            largest = num;
        }
    }

    return largest;
}
public static int findSmallest(ArrayList<Integer> numbers) {
    int smallest = numbers.get(0);

    for (int num : numbers) {
        if (num < smallest) {
            smallest = num;
        }
    }

    return smallest;
}
public static ArrayList<Integer> sortNumbers(ArrayList<Integer> numbers) {
    ArrayList<Integer> sorted = new ArrayList<>(numbers);

    for (int i = 0; i < sorted.size(); i++) {
        for (int j = i + 1; j < sorted.size(); j++) {
            if (sorted.get(i) > sorted.get(j)) {
                int temp = sorted.get(i);
                sorted.set(i, sorted.get(j));
                sorted.set(j, temp);
            }
        }
    }

    return sorted;
}
}
