package classwork.lesson5;

import java.util.Scanner;

public class EmployeeSalary {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Input your salary (monthly): ");
        int salary = scanner.nextInt();

        System.out.println("Input your experience (years): ");
        int experience = scanner.nextInt();

        System.out.println("Your yearly salary is: " + calculateYearlySalary(salary, experience));

    }

    public static int calculateYearlySalary(int salary, int experience) {
        int yearlySalary = salary * 12;
        if (experience >= 5) {
            return yearlySalary + 100;
        }
        return yearlySalary;
    }

}
