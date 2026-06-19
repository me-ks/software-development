import java.util.Scanner;
import java.io.IOException;

public class lab4 {
    public static void main(String[] args) {
        System.out.println("Розробник: Заблоцький М.С.");
        System.out.println("Лабораторна робота №4. Варіант №7");
        System.out.println("-----------------------------------");

        Scanner scanner = new Scanner(System.in);
        MatrixTransformer transformer = new MatrixTransformer();

        System.out.print("Введіть шлях до початкового файлу (наприклад, input.txt): ");
        String inputPath = scanner.nextLine();

        System.out.print("Введіть шлях до файлу результату (наприклад, output.txt): ");
        String outputPath = scanner.nextLine();

        try {
            transformer.readMatrixFromFile(inputPath);
            
            System.out.println("\nМатриця до обробки:");
            transformer.printToConsole();
            System.out.println("-----------------------------------");

            transformer.transpose();

            System.out.println("\nМатриця після транспонування:");
            transformer.printToConsole();
            System.out.println("-----------------------------------");

            transformer.writeMatrixToFile(outputPath);
            System.out.println("\nПрограма завершила роботу успішно.");

        } catch (IOException e) {
            System.err.println("\nПомилка при роботі з файлами: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("\nПомилка формату даних: Невірний формат чисел у файлі.");
        } catch (Exception e) {
            System.err.println("\nВиникла непередбачувана помилка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}