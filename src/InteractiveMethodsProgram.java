import java.util.Arrays;
import java.util.Scanner;

class InteractiveMethodsProgram {
    // 1. Метод для обчислення квадрата числа
    public static void printSquare(int number) {
        int square = number * number;
        System.out.println("number squared " + number + " equals " + square + ".");
    }
    // 2. Метод для обчислення об'єму циліндра
    public static double calculateCylinderVolume(double radius, double height) {
        return Math.PI * radius * radius * height;
    }
    // 3. Метод для обчислення суми елементів масиву
    public static int calculateArraySum(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return sum;
    }
    // 4. Метод для реверсу рядка
    public static String reverseString(String text) {
        StringBuilder reversed = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            reversed.append(text.charAt(i));
        }
        return reversed.toString();
    }
    // 5. Метод для піднесення до степеня
    public static long power(int a, int b) {
        long result = 1;
        for (int i = 0; i < b; i++) {
            result *= a;
        }
        return result;
    }
    // 6. Метод для багаторазового виведення тексту
    public static void printTextMultipleTimes(int n, String text) {
        for (int i = 0; i < n; i++) {
            System.out.println(text);
        }
    }
    // Головний метод з інтерактивним введенням
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Interactive program with ===\n");
        // Завдання 1: Квадрат числа
        System.out.println("1. Enter an integer: ");
        int number = scanner.nextInt();
        printSquare(number);
        // Завдання 2: Об'єм циліндра
        System.out.println("\n2. Enter the cylinder radius: ");
        double radius = scanner.nextDouble();
        System.out.println("Enter the cylinder height: ");
        double height = scanner.nextDouble();
        double volume = calculateCylinderVolume(radius, height);
        System.out.println("Volume of a cylinder with " + radius + " and height" + height + " equals " + volume + ".");

        // Завдання 3: Сума масиву
        System.out.println("\n3. Enter the number of array elements.: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.println("Enter " + size + "  integers:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        int sum = calculateArraySum(array);
        System.out.println("numeric array: " + Arrays.toString(array));
        System.out.println("The sum of all array elements equals " + sum + ".");
        // Очищення буфера після nextInt()
        scanner.nextLine();
        // Завдання 4: Реверс рядка
        System.out.println("\n4. Enter a string: ");
        String text = scanner.nextLine();
        String reversedText = reverseString(text);
        System.out.println("String in reverse order: " + reversedText);
        // Завдання 5: Піднесення до степеня
        System.out.println("\n5. Enter a: ");
        int a = scanner.nextInt();
        System.out.println("Enter b: ");
        int b = scanner.nextInt();
        long powerResult = power(a, b);
        System.out.println("Result " + a + "^" + b + " equals " + powerResult + ".");
        // Очищення буфера після nextInt()
        scanner.nextLine();
        // Завдання 6: Багаторазове виведення тексту
        System.out.println("\n6. Enter an integer n: ");
        int n = scanner.nextInt();
        scanner.nextLine(); // Очищення буфера
        System.out.println("Enter a text string: ");
        String outputText = scanner.nextLine();
        System.out.println("Final result:");
        printTextMultipleTimes(n, outputText);
        scanner.close();
    }
}