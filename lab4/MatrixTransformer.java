import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MatrixTransformer {
    private int[][] matrix;
    private int size;

    public void readMatrixFromFile(String inputPath) throws IOException {
        System.out.println("Спроба відкриття файлу: " + inputPath);
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath))) {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("Файл порожній або пошкоджений.");
            }
            
            size = Integer.parseInt(line.trim());
            matrix = new int[size][size];
            System.out.println("Розмірність квадратної матриці: " + size + "x" + size);

            for (int i = 0; i < size; i++) {
                line = reader.readLine();
                if (line == null) {
                    throw new IOException("Недостатньо рядків у файлі для матриці заданого розміру.");
                }
                String[] tokens = line.trim().split("\\s+");
                for (int j = 0; j < size; j++) {
                    matrix[i][j] = Integer.parseInt(tokens[j]);
                }
            }
            System.out.println("Матрицю успішно зчитано з файлу.");
        }
    }

    public void transpose() {
        System.out.println("Початок процесу транспонування матриці...");
        int[][] transposed = new int[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        matrix = transposed;
        System.out.println("Матрицю успішно транспоновано.");
    }

    public void writeMatrixToFile(String outputPath) throws IOException {
        System.out.println("Запис результату у файл: " + outputPath);
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            writer.println(size);
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    writer.print(matrix[i][j] + " ");
                }
                writer.println();
            }
            System.out.println("Дані успішно збережено.");
        }
    }

    public void printToConsole() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}