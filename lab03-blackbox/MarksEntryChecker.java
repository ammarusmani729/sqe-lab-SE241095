// Created for this submission because no instructor program was supplied.
import java.util.Scanner;

public class MarksEntryChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = input.nextInt();
        System.out.println(marks >= 0 && marks <= 100 ? "Accepted" : "Rejected");
    }
}
